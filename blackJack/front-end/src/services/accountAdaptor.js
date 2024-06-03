

export class accountAdaptor {
    resourcesUrl;

    constructor(resourcesUrl) {
        this.resourcesUrl = resourcesUrl;

        console.log("Created accountAdaptor for " + resourcesUrl)
    }

    async fetchJson(url, options = null) {
        try {
            let response = await fetch(url, options);

            if (response.ok) {
                return await response.json();
            } else {
                console.error("Error response:", response.status, response.statusText);
                const responseBody = !response.bodyUsed ? await response.text() : "";
                console.error("Response body:", responseBody);
                return null;
            }
        } catch (error) {
            console.error("Fetch error:", error);
            return null;
        }
    }


    async updateCredits(id, credits) {
        const body = JSON.stringify({playerCredits: credits});

        let response = await fetch(this.resourcesUrl + "/updateCredits/" + id, {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json',
            },
            body: body,
        });

        if (!response.ok) {
            console.error('Update failed session service:', response);
            return null;
        }

        return await response.json();
    }

    async asyncFindById(id) {
        const response = await fetch(this.resourcesUrl + "/" + id, {
            method: 'GET',
        });

        if (response.ok) {
            return await response.json();
        } else {
            throw new Error('Failed to fetch user profile');
        }
    }

    async updateWins(id, matchesWon) {
        const body = JSON.stringify({matchesWon: matchesWon});

        let response = await fetch(this.resourcesUrl + "/updateWins/" + id, {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json',
            },
            body: body,
        });

        if (!response.ok) {
            console.error('Update failed session service:', response);
            return null;
        }

        return await response.json();
    }

    async updateGamesPlayed(id, totalGamesPlayed) {
        const body = JSON.stringify({totalGamesPlayed: totalGamesPlayed});

        let response = await fetch(this.resourcesUrl + "/updateGamesPlayed/" + id, {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json',
            },
            body: body,
        });

        if (!response.ok) {
            console.error('Update failed session service:', response);
            return null;
        }

        return await response.json();
    }

    async updateStreak(id, streak) {
        const body = JSON.stringify({streak: streak});

        let response = await fetch(this.resourcesUrl + "/updateStreak/" + id, {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json',
            },
            body: body,
        });

        if (!response.ok) {
            console.error('Update failed session service:', response);
            return null;
        }

        return await response.json();
    }

    async updateGames(id, totalGamesPlayed) {
        const body = JSON.stringify({totalGamesPlayed: totalGamesPlayed});

        let response = await fetch(this.resourcesUrl + "/updateGames/" + id, {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json',
            },
            body: body,
        });

        if (!response.ok) {
            console.error('Update failed session service:', response);
            return null;
        }

        return await response.json();
    }

    async updateInvitedToLobby(id, invitedTo){
        const body = JSON.stringify({invitedTo: invitedTo});
        let response = await fetch(this.resourcesUrl + "/updateInvitedTo/" + id, {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json',
            },
            body: body,
        });

        if (!response.ok) {
            console.error('Update failed session service:', response);
            return null;
        }
        return await response.json();
    }


    async asyncSave(lobby) {
        try {
            const url = this.resourcesUrl + "/makeLobby";

            const response = await fetch(url, {
                method: 'POST', // Use POST method for creating a new lobby
                headers: {
                    'Content-Type': 'application/json',
                },
                body: JSON.stringify(lobby),
            });

            if (!response.ok) {
                throw new Error(`Failed to save. Status: ${response.status}`);
            }

            // Check if response body is not empty before parsing as JSON
            const responseBody = await response.text();
            if (!responseBody.trim()) {
                return null; // Return null if the response body is empty
            }

            // Map JSON object to an instance of the Offer class
            return JSON.parse(responseBody);
        } catch (e) {
            console.error(e);
            throw e; // Make sure to rethrow the error
        }
    }

    async asyncFriendRequest(id,friendId){
        try {
            let url;

            url = this.resourcesUrl +"/"+ id +"/addFriend/" + friendId;


            const response = await fetch(url, {
                method: 'post',
                headers: {
                    'Content-Type': 'application/json',
                },
            });

            if (!response.ok) {
                throw new Error(`Failed to befriend. Status: ${response.status}`);
            }

            // Check if response body is not empty before parsing as JSON
            const responseBody = await response.text();
            if (!responseBody.trim()) {
                return null; // Return null if the response body is empty
            }

            // Map JSON object to an instance of the Offer class
            return JSON.parse(responseBody);
        } catch (e) {
            console.error(e);
            throw e; // Make sure to rethrow the error
        }

    }
    async asyncHasFriend(accountId, friendId) {
        try {
            let url = this.resourcesUrl + "/" + accountId + "/hasFriend/" + friendId;

            const response = await fetch(url, {
                method: 'get',
                headers: {
                    'Content-Type': 'application/json',
                },
            });

            if (!response.ok) {
                throw new Error(`Failed to check friend status. Status: ${response.status}`);
            }

            // Check if response body is not empty before parsing as JSON
            const responseBody = await response.text();
            if (!responseBody.trim()) {
                return null; // Return null if the response body is empty
            }

            // Parse the response as JSON
            return JSON.parse(responseBody);
        } catch (e) {
            console.error(e);
            throw e; // Make sure to rethrow the error
        }
    }
    async updateClaimed(id, claimedThousand, claimedTwoThousand) {
        const body = JSON.stringify({claimedThousand: claimedThousand, claimedTwoThousand: claimedTwoThousand});
        let response = await fetch(this.resourcesUrl + "/updateClaimedChips/" + id, {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json',
            },
            body: body,
        });
    }

    async asyncRemoveFriend(accountId, friendId) {
        try {
            let url = this.resourcesUrl + "/" + accountId + "/removeFriend/" + friendId;

            const response = await fetch(url, {
                method: 'delete',
                headers: {
                    'Content-Type': 'application/json',
                },
            });

            if (!response.ok) {
                throw new Error(`Failed to remove friend. Status: ${response.status}`);
            }

            // Check if response body is not empty before parsing as JSON
            const responseBody = await response.text();
            if (!responseBody.trim()) {
                return null; // Return null if the response body is empty
            }

            // Parse the response as JSON
            return JSON.parse(responseBody);
        } catch (e) {
            console.error(e);
            throw e; // Make sure to rethrow the error
        }
    }






    async updateName(id, displayName, token) {
        const body = JSON.stringify({displayName});
        let response = await fetch(`${this.resourcesUrl}/updateDisplayName/${id}`, {
            method: 'PUT',
            headers: {
                'Content-Type': 'application/json',
                'Authorization': token,
            },
            body: body,
        });

        if (!response.ok) {
            console.error('Update failed:', response);
            return null;
        }

        if (response.ok) {
            return await this.fetchJson(`${this.resourcesUrl}/${id}`);
        } else {
            console.log(response);
            return response;
        }
    }
    async setPlayerHand(id, cardList) {
        const body = JSON.stringify({playerHand:cardList}); // Send cardList directly as an array
        let response;
        try {
            response = await fetch(`${this.resourcesUrl}/setPlayerHand/${id}`, {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json',
                },
                body: body,
            });
        } catch (networkError) {
            console.error('Network error:', networkError);
            return null;
        }

        if (!response.ok) {
            console.error('Player hand update failed:', response.status, response.statusText);
            try {
                // Attempt to parse error response as JSON
                const errorData = await response.json();
                console.error('Error details:', errorData);
            } catch (jsonError) {
                // If parsing fails, log the plain text response
                const textError = await response.text();
                console.error('Failed to parse response as JSON. Response text:', textError);
            }
            return null;
        }

        try {
            return await response.json();
        } catch (error) {
            console.error('Failed to parse response as JSON:', error);
            return null;
        }
    }


    async updateCountry(id, country, token) {
        const body = JSON.stringify({country: country});
        let response = await fetch(`${this.resourcesUrl}/updateCountry/${id}`, {
            method: 'PUT',
            headers: {
                'Content-Type': 'application/json',
                'Authorization': token,
            },
            body: body,
        });

        if (!response.ok) {
            console.error('Update failed:', response);
            return null;
        }

        if (response.ok) {
            return await this.fetchJson(`${this.resourcesUrl}/${id}`);
        } else {
            console.log(response);
            return response;
        }
    }

    async updateProfilePicture(id, profilePicture, token) {
        let formData = new FormData();
        formData.append('file', profilePicture);

        let response = await fetch(`${this.resourcesUrl}/uploadProfileImage/${id}`, {
            method: 'POST',
            headers: {
                'Authorization': token,
            },
            body: formData,
        });

        if (!response.ok) {
            console.error('Update failed:', response);
            return null;
        }

        if (response.ok) {
            return await this.fetchJson(`${this.resourcesUrl}/${id}`);
        } else {
            console.log(response);
            return response;
        }
    }

    async asyncDeleteById(id) {
        try {
            const response = await fetch(this.resourcesUrl + '/' + id, {
                method: 'DELETE'
            });

            if (!response.ok) {
                console.error("Error deleting account:", response.status, response.statusText);
                return {success: false, message: `Failed to delete account. Status: ${response.status}`};
            }

            // Check if response body is not empty before parsing as JSON
            const responseBody = await response.text();
            if (responseBody) {
                return JSON.parse(responseBody);
            }

            // If response body is empty, return a success message or another appropriate value
            return {success: true, message: "Account deleted successfully."};
        } catch (error) {
            console.error("Error deleting account:", error);
            throw error;
        }
    }

    async asyncInvite(accountId,friendId, lobbyId) {
        try {
            const url = this.resourcesUrl +"/"+ accountId +"/sendInvitation/"+ friendId +"/"+ lobbyId;

            const response = await fetch(url, {
                method: 'POST', // Use POST method for creating a new lobby
                headers: {
                    'Content-Type': 'application/json',
                },
            });

            if (!response.ok) {
                throw new Error(`Failed to save. Status: ${response.status}`);
            }

            // Parse response body to extract the ID of the newly created lobby
            return await response.json(); // Return the updated lobby object
        } catch (e) {
            console.error(e);
            throw e; // Make sure to rethrow the error
        }
    }






}


// static async updateEmail(id, newEmail) {
//     try {
//         const response = await fetch(this.resourcesUrl + "/updateEmail/" + id, {
//             method: 'PUT',
//             headers: {
//                 'Content-Type': 'application/json'
//             },
//             body: JSON.stringify({ email: newEmail })
//         });
//
//         if (!response.ok) {
//             throw new Error(`Failed to update email. Status: ${response.status}`);
//         }
//
//         return await response.json();
//     } catch (error) {
//         console.error(`Error updating email:`, error);
//         return null;
//     }
// }
    // static async updateEmail(id, newEmail) {
    //     try {
    //         const response = await fetch(this.resourcesUrl + "/updateEmail/" + id, {
    //             method: 'PUT',
    //             headers: {
    //                 'Content-Type': 'application/json'
    //             },
    //             body: JSON.stringify({ email: newEmail })
    //         });
    //
    //         if (!response.ok) {
    //             throw new Error(`Failed to update email. Status: ${response.status}`);
    //         }
    //
    //         return await response.json();
    //     } catch (error) {
    //         console.error(`Error updating email:`, error);
    //         return null;
    //     }
    // }





