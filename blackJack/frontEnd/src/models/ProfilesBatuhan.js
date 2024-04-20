export class ProfilesBatuhan {
    constructor(id, name, age, country, profilePicture, email, gamesWon, credits, totalGamesPlayed) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.country = country;
        this.profilePicture = profilePicture;
        this.email = email;
        this.gamesWon = gamesWon;
        this.credits = credits;
        this.totalGamesPlayed = totalGamesPlayed;
    }

    static copyConstructor(profile) {
        if (profile === null || profile === undefined) return null;
        return Object.assign(new ProfilesBatuhan(), profile);
    }
}