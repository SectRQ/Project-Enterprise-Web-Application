export class SessionService {
    BROWSER_STORAGE_ITEM_NAME;
    RESOURCES_URL;
    _token;
    _user;

    constructor(resourcesUrl, browserStorageItemName) {
        this.BROWSER_STORAGE_ITEM_NAME = browserStorageItemName;
        this.RESOURCES_URL = resourcesUrl;
        this._token = null;
        this._user = null;
        this.getTokenFromBrowserStorage();
    }

    get token() {
        return sessionStorage.getItem("token");
    }

    async asyncSignIn(email, password) {
        const body = JSON.stringify({email: email, password: password});
        let response = await fetch(this.RESOURCES_URL + "/login", {
            method: 'POST',
            headers: {'Content-Type': 'application/json'},
            body: body,
            credentials: 'include',
        });

        if (!response.ok) {
            console.error('Sign-in failed session service:', response);
            return null;
        }

        if (response.ok) {
            let user = await response.json();
            this.saveTokenIntoBrowserStorage(
                response.headers.get('Authorization'),
                user
            );
            console.log("Signed in. User:", this._user);
            return user;
        } else {
            console.log(response);
            return response;
        }
    }

    async signUp(displayName, email, password, confirmPassword) {
        const body = JSON.stringify({
            displayName: displayName,
            email: email,
            password: password,
            confirmPassword: confirmPassword
        });
        let response = await fetch(this.RESOURCES_URL + "/signup", {
            method: 'POST',
            headers: {'Content-Type': 'application/json'},
            body: body,
            credentials: 'include',
        });

        if (!response.ok) {
            console.error('Sign-up failed session service:', response);
            return null;
        }

        if (response.ok) {
            return await response.json();
        } else {
            console.log(response);
            return response;
        }
    }

    saveTokenIntoBrowserStorage(token, user) {
        this._token = token;
        this._user = user;

        if (token === null) {
            window.sessionStorage.removeItem(this.BROWSER_STORAGE_ITEM_NAME);

            // removes the token from localStorage if localStorage and sessionStorage are equal
            if (window.localStorage === window.sessionStorage) {
                window.sessionStorage.removeItem(this.BROWSER_STORAGE_ITEM_NAME);
                window.sessionStorage.removeItem(this.BROWSER_STORAGE_ITEM_NAME + "_ACC");

                window.localStorage.removeItem(this.BROWSER_STORAGE_ITEM_NAME);
                window.localStorage.removeItem(this.BROWSER_STORAGE_ITEM_NAME + "_ACC");

            }
        } else {
            // save the new token in localStorage and sessionStorage
            window.sessionStorage.setItem(this.BROWSER_STORAGE_ITEM_NAME, token);
            window.localStorage.setItem(this.BROWSER_STORAGE_ITEM_NAME, token);
            window.sessionStorage.setItem(this.BROWSER_STORAGE_ITEM_NAME + "_ACC", JSON.stringify(user));
            window.localStorage.setItem(this.BROWSER_STORAGE_ITEM_NAME + "_ACC", JSON.stringify(user));

        }
    }

    getTokenFromBrowserStorage() {
        if (this._token !== null) return this._token;

        this._token = window.sessionStorage.getItem(this.BROWSER_STORAGE_ITEM_NAME);
        let jsonAccount = window.sessionStorage.getItem(
            this.BROWSER_STORAGE_ITEM_NAME + "_ACC"
        );

        if (this._token === null && jsonAccount) {
            const localStorageToken = JSON.parse(jsonAccount).token;

            if (localStorageToken) {
                window.sessionStorage.setItem(
                    this.BROWSER_STORAGE_ITEM_NAME,
                    localStorageToken
                );
                this._token = localStorageToken;
            }
        }

        return this._token;
    }

    async fetchAllUsers() {
        const response = await fetch(this.RESOURCES_URL + "/account/all", {
            method: 'GET',
            headers: {
                'Authorization': this.token,
            }
        });

        if (response.ok) {
            return await response.json();
        } else {
            throw new Error('Failed to fetch user profile');
        }
    }

    async fetchUserProfile(id) {
        const response = await fetch(this.RESOURCES_URL + "/profileBatuhan/" + id, {
            method: 'GET',
            headers: {
                'Authorization': this.token,
            }
        });

        if (response.ok) {
            return await response.json();
        } else {
            throw new Error('Failed to fetch user profile');
        }
    }


    signOut() {
        console.log("Signing out...");
        this.saveTokenIntoBrowserStorage(null, null);
        console.log("Signed out. token:", this._token);
    }

    isAuthenticated() {
        return this.token !== null;
    }

    async updateMailProfile(id, email) {
        const body = JSON.stringify({email: email});
        let response = await fetch(this.RESOURCES_URL + "/updateEmail/" + id, {
            method: 'PUT',
            headers: {
                'Content-Type': 'application/json',
                'Authorization': this.token,
            },
            body: body,
        });

        if (!response.ok) {
            console.error('Update failed session service:', response);
            return null;
        }

        if (response.ok) {
            return await response.json();
        } else {
            console.log(response);
            return response;
        }
    }

    async updateProfilePicture(id, profilePicture) {
        let formData = new FormData();
        formData.append('file', profilePicture);

        let response = await fetch(this.RESOURCES_URL + "/uploadProfileImage/" + id, {
            method: 'POST',
            headers: {
                'Authorization': this.token,
            },
            body: formData,
        });

        if (!response.ok) {
            console.error('Update failed session service:', response);
            return null;
        }

        if (response.ok) {
            return await response.json();
        } else {
            console.log(response);
            return response;
        }
    }

    async updateName(id, displayName) {
        const body = JSON.stringify({displayName: displayName});
        let response = await fetch(this.RESOURCES_URL + "/updateDisplayName/" + id, {
            method: 'PUT',
            headers: {
                'Content-Type': 'application/json',
                'Authorization': this.token,
            },
            body: body,
        });

        if (!response.ok) {
            console.error('Update failed session service:', response);
            return null;
        }

        if (response.ok) {
            return await this.fetchUserProfile(id);
        } else {
            console.log(response);
            return response;
        }
    }
    async updateAge(id, age) {
        const body = JSON.stringify({age: age});
        let response = await fetch(this.RESOURCES_URL + "/updateAge/" + id, {
            method: 'PUT',
            headers: {
                'Content-Type': 'application/json',
                'Authorization': this.token,
            },
            body: body,
        });

        if (!response.ok) {
            console.error('Update failed session service:', response);
            return null;
        }

        if (response.ok) {
            return await this.fetchUserProfile(id);
        } else {
            console.log(response);
            return response;
        }

    }
    async updateCountry(id, country) {
        const body = JSON.stringify({country: country});
        let response = await fetch(this.RESOURCES_URL + "/updateCountry/" + id, {
            method: 'PUT',
            headers: {
                'Content-Type': 'application/json',
                'Authorization': this.token,
            },
            body: body,
        });

        if (!response.ok) {
            console.error('Update failed session service:', response);
            return null;
        }

        if (response.ok) {
            return await this.fetchUserProfile(id);
        } else {
            console.log(response);
            return response;
        }
    }

    // async updateProfilePicture(id, profilePicture) {
    //     let response = await fetch(this.RESOURCES_URL + "/updateProfilePicture/" + id, {
    //         method: 'PUT',
    //         headers: {
    //             'Content-Type': 'application/json',
    //             'Authorization': this.token,
    //         },
    //         body: JSON.stringify(profilePicture),
    //     });
    //
    //     if (!response.ok) {
    //         console.error('Update failed session service:', response);
    //         return null;
    //     }
    //
    //     if (response.ok) {
    //         return await response.json();
    //     } else {
    //         console.log(response);
    //         return response;
    //     }
    // }
    // async updateProfilePicture(id, profilePicture) {
    //     const body = JSON.stringify({profilePicture: profilePicture});
    //     let response = await fetch(this.RESOURCES_URL + "/updateProfilePicture/" + id, {
    //         method: 'PUT',
    //         headers: {
    //             'Content-Type': 'application/json',
    //             'Authorization': this.token,
    //         },
    //         body: body,
    //     });
    //
    //     if (!response.ok) {
    //         console.error('Update failed session service:', response);
    //         return null;
    //     }
    //
    //     if (response.ok) {
    //         return await response.json();
    //     } else {
    //         console.log(response);
    //         return response;
    //     }
    // }
}
