export class Lobby {
    constructor(id, name, openOrClosed, players) {
        this.id = id;
        this.name = name;
        this.openOrClosed = openOrClosed;
        this.players = players || []; // Initialize players as an empty array if not provided
    }

    getId() {
        return this.id;
    }

    setId(id) {
        this.id = id;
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
