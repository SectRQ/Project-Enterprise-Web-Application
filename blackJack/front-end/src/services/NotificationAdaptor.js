export class NotificationAdaptor {
    socketUrl;          // socket-url
    socket = null;      // connection socket (upgraded with async programming compatibility)
    handlersByTopic;    // <string, ((string) => void)[]>

    constructor(socketUrl) {
        this.socketUrl = socketUrl.replace("http://", "ws://");
        this.handlersByTopic = new Map();
        this.connect();
    }

    connect() {
        this.socket = new WebSocket(this.socketUrl);

        // Reference to 'this' for use in callbacks
        const thisAdaptor = this;

        // Upgrade the socket with async capabilities
        this.socket._isConnected = new Promise(function (resolve, reject) {
            thisAdaptor.socket.onopen = function (event) {
                console.log(`Connection successful on ${thisAdaptor.socketUrl}`);
                resolve(thisAdaptor.socket);
            };
            thisAdaptor.socket.onerror = function (error) {
                console.log(`ERROR on ${thisAdaptor.socketUrl}:`, error);
                reject(error);
            };
        });

        this.socket.asyncSend = async function (msg) {
            await thisAdaptor.socket._isConnected;
            thisAdaptor.socket.send(msg);
        };

        this.socket.onmessage = function (e) {
            console.log('Received message:', e.data);  // Add this line for logging the message
            try {
                let msg = e.data.split(' ');
                let action = msg[0];
                let topic = msg[1];
                console.log('Received msg:', msg);  // Add this line for logging the message
                console.log('Received msg action:', action);  // Add this line for logging the message

                if (action === "notify") {
                    console.log(`Received notification for ${topic}`);
                    thisAdaptor.distributeNotification(topic);
                } else {
                    console.log("no action")
                }
            } catch (error) {
                console.error('Failed to parse message:', e.data);
            }
        };

        this.socket.onclose = function (reason) {
            console.log(`Server closed ${thisAdaptor.socketUrl}, reason:`, reason);
            thisAdaptor.socket = null;
            thisAdaptor.reconnect();
        };

        console.log(`Created notification adaptor for ${this.socketUrl}...`);
    }

    reconnect() {
        console.log('Attempting to reconnect WebSocket...');
        setTimeout(() => {
            this.connect();
        }, 1000); // Attempt to reconnect after 1 second
    }

    async subscribe(topic, handlerCB) {
        if (topic == null) return;

        let handlers = this.handlersByTopic.get(topic.toString());
        if (handlers == null) {
            this.handlersByTopic.set(topic.toString(), [handlerCB]);
            await this.socket.asyncSend(JSON.stringify({ action: 'subscribe', topic }));
            console.log(`Subscribed notification handler for ${topic}`);
        } else {
            const index = handlers.indexOf(handlerCB);
            if (index < 0) {
                handlers.push(handlerCB);
            } else {
                console.log(`WARNING duplicate handler subscription for ${topic}`);
            }
        }
    }

    async unsubscribe(topic, handlerCB) {
        if (topic == null) return;

        let handlers = this.handlersByTopic.get(topic.toString());
        if (handlers != null) {
            const index = handlers.indexOf(handlerCB);
            if (index > -1) {
                handlers.splice(index, 1);
                if (handlers.length === 0) {
                    this.handlersByTopic.delete(topic.toString());
                    await this.socket.asyncSend(JSON.stringify({ action: 'unsubscribe', topic }));
                }
            } else {
                console.log(`Handler not found for topic ${topic}`);
            }
        } else {
            console.log(`No handlers for topic ${topic}`);
        }
    }

    notify(topic) {
        if (this.socket && this.socket.readyState === WebSocket.OPEN) {
            this.socket.send(JSON.stringify({ action: 'notify', topic }));
            console.log('WebSocket notify sent to topic:', topic);
        } else {
            console.error('WebSocket is not connected or not open.');
        }
        this.distributeNotification(topic);
    }

    distributeNotification(topic) {
        let handlers = this.handlersByTopic.get(topic.toString());
        if (handlers != null) {
            for (let handlerCB of handlers) {

                handlerCB(topic);
            }
        } else {
            console.log(`WARNING obsolete notification for ${topic}`);
        }
    }

    async unsubscribeAll(handlerCB) {
        for (let key of this.handlersByTopic.keys()) {
            await this.unsubscribe(key, handlerCB);
        }
    }

    disconnect() {
        if (this.socket != null) {
            this.socket.close();
        }
        console.log(`Disconnected from ${this.socketUrl}`);
        this.socket = null;
    }
    async sendFriendRequest(fromUsername, toUsername) {
        if (this.socket && this.socket.readyState === WebSocket.OPEN) {
            let friendRequest = {
                action: "friendRequest",
                from: fromUsername,
                to: toUsername
            };
            await this.socket.asyncSend(JSON.stringify(friendRequest));
            console.log('WebSocket friend request sent from:', fromUsername, ' to:', toUsername);
        } else {
            console.error('WebSocket is not connected or not open.');
        }
    }
    // async sendLobbyInvite(lobbyId, fromUsername, toUsername) {
    //     if (this.socket && this.socket.readyState === WebSocket.OPEN) {
    //         await this.notify(toUsername);
    //         console.log('WebSocket lobby invite sent from:', fromUsername, ' to:', toUsername);
    //     } else {
    //         console.error('WebSocket is not connected or not open.');
    //     }
    // }
}
