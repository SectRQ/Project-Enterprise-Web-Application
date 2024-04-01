export class Lobby {
    constructor(id, name, openOrClosed, members, capacity) {
        this.id = id;
        this.name = name;
        this.openOrClosed = openOrClosed;
        this.members = members || [];// Initialize capacity as an empty array if not provided
        this.capacity=capacity;
    }

    getId() {
        return this.id;
    }

    get members() {
        return this._members;
    }

    set members(value) {
        this._members = value;
    }

    setId(id) {
        this.id = id;
    }

    get lobbySize() {
        return this._lobbySize;
    }

    set lobbySize(value) {
        this._lobbySize = value;
    }

    getName() {
        return this.name;
    }

    setName(name) {
        this.name = name;
    }

    isOpenOrClosed() {
        return this.openOrClosed;
    }

    setOpenOrClosed(openOrClosed) {
        this.openOrClosed = openOrClosed;
    }

    getPlayers() {
        return this.players;
    }

    setPlayers(players) {
        this.players = players;
    }
}
