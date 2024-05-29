import fetchIntercept from 'fetch-intercept';
export class FetchInterceptor {
    static theInstance; // the singleton instance that has been registered
    session;
    router;
    unregister; // callback function to unregister this instance at shutdown

    constructor(session, router) {
        FetchInterceptor.theInstance = this;
        this.session = session;
        this.router = router;
        this.unregister = fetchIntercept.register(this);
        console.log("FetchInterceptor has been registered; current token = ", FetchInterceptor.theInstance.session.getTokenFromBrowserStorage());    }

    request(url, options) {
        let token = FetchInterceptor.theInstance.session.getTokenFromBrowserStorage();
        console.log("FetchInterceptor request: ", url, options, token);

        if (token == null) {
            return [url, options];
        } else if (options == null) {
            return [url, { headers: { Authorization: token } }];
        } else {
            let newOptions = { ...options };
            // combine existing headers with new Authorization header
            newOptions.headers = { ...options.headers, Authorization: token };

            // console.log("FetchInterceptor request: ", url, newOptions);
            return [url, newOptions];
        }
    }

    requestError(error) {
        // Called when an error occurred during another 'request' interceptor call
        console.log("FetchInterceptor requestError: ", error);
        return Promise.reject(error);
    }

    response(response) {
        // console.log("FetchInterceptor response: ", response);
        FetchInterceptor.theInstance.tryRecoverNewJWToken(response);
        if (response.status >= 400 && response.status < 600) {
            FetchInterceptor.theInstance.handleErrorInResponse(response);
        }
        return response;
    }

    responseError(error) {
        // Handle a fetch error
        console.log("FetchInterceptor responseError: ", error);
        return Promise.reject(error);
    }
    async handleErrorInResponse(response) {
        if (response.status == 401) {
            console.log("gaat fout 401")
        } else if (response.status !== 406) {
            // 406='Not Acceptable' error is used for logon failure
            let error = await response.json();
            console.log("FetchInterceptor response error data: ", error);
            let errorMessage = `Request-url = ${response.request.url}`
                + `<br>Response status code = ${response.status}`
                + `<br>Error Message = ${error.error}: ${error.message}`
            if (FetchInterceptor.theInstance.session.router) {
                FetchInterceptor.theInstance.session.router.push({ name: 'ERROR', params: { message: errorMessage}});  // vue-router
            } else {
                console.error('FetchInterceptor.theInstance.session.router is undefined');
            }
        }
    }

    tryRecoverNewJWToken(response) {
        // check the response on the availability of a JWT and request the session service to save that
        const newToken = response.headers.get('Authorization');
        if (newToken) {
            FetchInterceptor.theInstance.session.saveTokenIntoBrowserStorage(newToken);
        }
    }
}
