export class lobbyAdaptor {
    resourcesUrl;

    constructor(resourcesUrl) {
        this.resourcesUrl = resourcesUrl;
        // this.accountAdaptor = accountAdaptor; // Assign the accountAdaptor instance

        console.log("Created lobbyAdaptor for " + resourcesUrl);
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

    async asyncFindAll() {
        return await this.fetchJson(this.resourcesUrl);
    }

    async asyncFindById(id) {
        console.log('found (' + id + ')...');
        console.log('resourcesUrl:', this.resourcesUrl);

        // Fetch the lobby by its ID


        if (id === null) {
            console.error(`No lobby found with ID ${id}`);
            return;
        }

        try {
            const offerData = await this.fetchJson(this.resourcesUrl+"/"+id);

            if (!offerData) {
                console.error(`No offer found with ID ${id}`);
                return null;
            }

            return offerData;
        } catch (error) {
            console.error(`Error fetching offer with ID ${id}:`, error);
            return null; // Handle the error by returning null or another default value
        }
    }

    async asyncAddMemberToLobby(lobbyId, accountId) {
        try {
           const url = this.resourcesUrl + "/" + lobbyId + "/addMember/" + accountId
            // Make a POST request to the endpoint to add the member to the lobby
            const response = await fetch(url, {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json'
                }
            });

            if (!response.ok) {
                throw new Error(`Failed to add member to lobby. Status: ${response.status}`);
            }


            // Update the lobby in the local state if needed
            // Handle the response as needed
            return await response.json();
        } catch (error) {
            console.error(`Error adding member to lobby with ID ${lobbyId}:`, error);
            throw error;
        }
    }

    async asyncSave(accountId, lobby) {
        try {
            const url = this.resourcesUrl + "/createdLobbyBy/" + accountId;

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

            // Parse response body to extract the ID of the newly created lobby
            const responseBody = await response.json();
            // Update the lobby object with the returned ID
            lobby.id = responseBody.id;
            lobby.lobbyMaker = responseBody.lobbyMaker

            return lobby; // Return the updated lobby object
        } catch (e) {
            console.error(e);
            throw e; // Make sure to rethrow the error
        }
    }
    async asyncInititializeDeck(id) {
        try {
            const url = this.resourcesUrl + "/deck/"+id;

            const response = await fetch(url, {
                method: 'POST', // Use POST method for creating a new lobby
                headers: {
                    'Content-Type': 'application/json',
                },
            });

            if (!response.ok) {
                throw new Error(`Failed to remove member to lobby. Status: ${response.status}`);
            }

            // Update the lobby in the local state if needed
            // Handle the response as needed

            return await response.json();
        } catch (error) {
            console.error(`Error adding member to lobby with ID ${id}:`, error);
            throw error;
        }
    }

    async asyncUpdate(lobby) {
        try {
            let url;

            // If the offer ID is not 0, it means it's an existing offer
            url = this.resourcesUrl + "/" + lobby.id;

            const response = await fetch(url, {
                method: 'PUT',
                headers: {
                    'Content-Type': 'application/json',
                },
                body: JSON.stringify(lobby),
            });

            if (!response.ok) {
                throw new Error(`Failed to save/update offer. Status: ${response.status}`);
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

    async asyncDeleteById(id) {
        try {
            const response = await fetch(this.resourcesUrl+'/'+ id, {
                method: 'DELETE'
            });

            if (!response.ok) {
                console.error("Error deleting offer:", response.status, response.statusText);
                return { success: false, message: `Failed to delete lobby. Status: ${response.status}` };
            }

            // Check if response body is not empty before parsing as JSON
            const responseBody = await response.text();
            if (responseBody) {
                return JSON.parse(responseBody);
            }

            // If response body is empty, return a success message or another appropriate value
            return { success: true, message: "lobby deleted successfully." };
        } catch (error) {
            console.error("Error deleting offer:", error);
            throw error;
        }
    }
    async asyncRemoveMember(lobbyId,accountId){
        try {
            // Fetch the lobby by its ID
            const lobby = await this.asyncFindById(lobbyId);

            if (!lobby) {
                console.error(`No lobby found with ID ${lobbyId}`);
                return null;
            }
            const url=this.resourcesUrl+"/"+lobbyId+"/removeMember/"+accountId
            // Make a POST request to the endpoint to add the member to the lobby
            const response = await fetch(url, {
                method: 'POST',
                headers: {
                    'Content-Type': 'application/json'
                }
            });

            if (!response.ok) {
                throw new Error(`Failed to remove member to lobby. Status: ${response.status}`);
            }

            // Update the lobby in the local state if needed
            const updatedLobby = await response.json();
            // Handle the response as needed

            return updatedLobby;
        } catch (error) {
            console.error(`Error adding member to lobby with ID ${lobbyId}:`, error);
            throw error;
        }
    }
    async findInvitedTo(accountId) {
        const response = await fetch(this.resourcesUrl + "/invitedTo/" + accountId, {
            method: 'GET',
        });

        if (response.ok) {
            return await response.json();
        } else {
            throw new Error('Failed to fetch user profile');
        }
    }
    async getLobbyMembers(lobbyId) {
        const response = await fetch(this.resourcesUrl + "/getMembers/" + lobbyId, {
            method: 'GET',
        });

        if (response.ok) {
            return await response.json();
        } else {
            throw new Error('Failed to fetch user profile');
        }
    }


}
