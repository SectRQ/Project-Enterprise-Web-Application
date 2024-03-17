export class Statistic {

    id;
    name;
    country;
    profilePicture;
    flag;
    wins;
    gamesPlayed;

    constructor(id, name, country, profilePicture, flag, wins, gamesPlayed) {
        this.id = id;
        this.name = name;
        this.country = country;
        this.profilePicture = profilePicture;
        this.flag = flag
        this.wins = wins;
        this.gamesPlayed = gamesPlayed;
    }

    static createSampleStatistic(pId = 0) {
        const name = (Math.random()).toString(36).substring(2, 10);
        const countries = ["Nederland", "Belgie", "Duitsland", "Frankrijk", "Spanje", "Italie", "Verenigd Koninkrijk"];
        const profilePicture = `https://source.unsplash.com/collection/${Math.floor(Math.random() * 2200000000)}/200x200`;
        const country = countries[Math.floor(Math.random() * countries.length)];
        const wins = Math.floor(Math.random() * 100);
        const totalplayed=wins+Math.floor(Math.random() * 100);
        const loses =totalplayed-wins;
        let totalCredtis = (wins * 175)-(loses*20);
        if(totalCredtis<0){
            totalCredtis=0;
        }
        const flags = {
            "Nederland": "/flags/netherlands.png",
            "Belgie": "/flags/belgium.png",
            "Duitsland": "/flags/germany.png",
            "Frankrijk": "/flags/france.png",
            "Spanje": "/flags/spain.png",
            "Italie": "/flags/italy.png",
            "Verenigd Koninkrijk": "/flags/uk.png"
        };
        const flag = flags[country];

        return new Statistic(pId, name, country, profilePicture, flag, wins, totalCredtis);
    }

    static copyConstructor(statistic) {
        if (statistic === null || statistic === undefined) return null;
        return Object.assign(new Statistic(), statistic);
    }

    static equals(selectedStatistic, clonedStatistic) {
        return selectedStatistic.id === clonedStatistic.id &&
            selectedStatistic.tag === clonedStatistic.tag &&
            selectedStatistic.gamesPlayed === clonedStatistic.gamesPlayed &&
            selectedStatistic.wins === clonedStatistic.wins;
    }

}