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
            this._user = null
            window.sessionStorage.removeItem(this.BROWSER_STORAGE_ITEM_NAME);
            window.sessionStorage.removeItem(this.BROWSER_STORAGE_ITEM_NAME + "_ACC");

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
        const response = await fetch(this.RESOURCES_URL + "/profile/" + id, {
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

    async sendResetLink(email) {
        const body = JSON.stringify({email: email});
        let response = await fetch(this.RESOURCES_URL + "/requestPasswordReset", {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json'
            },
            body: body,
        });

        if (!response.ok) {
            console.error('Update failed:', response);
            return null;
        }

        if (response.ok) {
            return await response.json();
        } else {
            throw new Error('Failed to send reset link')
        }
    }

    /**
     * Updates the user's password by verifying the current password and setting a new one.
     *
     * @param {number} accountId - The unique ID of the account whose password is being updated.
     * @param {string} currentPassword - The user's current password to verify their identity.
     * @param {string} newPassword - The new password to set for the account.
     * @param {string} confirmPassword - The confirmation of the new password to ensure accuracy.
     * @returns {Promise<any>} A promise resolving to the server's response if the update is successful.
     * @throws {Error} Throws an error if the password update fails or the server returns a non-OK response.
     */
    async changePassword(accountId, currentPassword, newPassword, confirmPassword) {
        const body = JSON.stringify({
            accountId: accountId,
            currentPassword: currentPassword,
            newPassword: newPassword,
            confirmPassword: confirmPassword
        });

        try {
            const response = await fetch(this.RESOURCES_URL + "/changePassword", {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json'
                },
                body: body,
            });

            if (!response.ok) {
                const errorData = await response.json();
                console.error('Update failed:', errorData);
                throw new Error(errorData.message || 'Failed to update password');
            }

            // Parse and return the JSON response if the request is successful
            return await response.json();
        } catch (error) {
            console.error('Error updating password:', error);
            throw error; // Re-throw the error so it can be handled by the calling function
        }
    }


    async updatePassword(activationCode, password, confirmPassword) {
        const body = JSON.stringify({
            activationCode: activationCode,
            password: password,
            confirmPassword: confirmPassword
        });
        let response = await fetch(this.RESOURCES_URL + "/resetPassword", {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json'
            },
            body: body,
        });

        if (!response.ok) {
            console.error('Update failed:', response);
            return null;
        }

        if (response.ok) {
            return await response.json();
        } else {
            throw new Error('Failed to update password')
        }
    }

    signOut() {
        console.log("Signing out...");
        this.saveTokenIntoBrowserStorage(null, null);
        sessionStorage.clear()
        console.log("Signed out. token:", this._token);
    }

    isAuthenticated() {
        return this.token !== null;
    }

}
