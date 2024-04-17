export class Statistic {

    id;
    name;
    country;
    profilePicturePath;
    flag_Image_Path;
    wins;
    totalCredits;
    rank;

    constructor(id, name, country, profilePicturePath, flag_Image_Path, wins, gamesPlayed,rank=null) {
        this.id = id;
        this.name = name;
        this.country = country;
        this.profilePicturePath = profilePicturePath;
        this.flag_Image_Path = flag_Image_Path
        this.wins = wins;
        this.totalCredits = gamesPlayed;
        this.rank=rank;
    }

    static createSampleStatistic(pId = 0) {
        const name = (Math.random()).toString(36).substring(2, 10);
        const countries = ["Nederland", "Belgie", "Duitsland", "Frankrijk", "Spanje", "Italie", "Verenigd Koninkrijk"];
        const profilePicturePath = `https://source.unsplash.com/collection/${Math.floor(Math.random() * 2200000000)}/200x200`;
        const country = countries[Math.floor(Math.random() * countries.length)];
        const wins = Math.floor(Math.random() * 100);
        const totalplayed=wins+Math.floor(Math.random() * 100);
        const loses =totalplayed-wins;

        let totalCredtis = (wins * 15)-(loses*8);


        const flag_Image_Path = {
            "Nederland": "/flags/netherlands.png",
            "Belgie": "/flags/belgium.png",
            "Duitsland": "/flags/germany.png",
            "Frankrijk": "/flags/france.png",
            "Spanje": "/flags/spain.png",
            "Italie": "/flags/italy.png",
            "Verenigd Koninkrijk": "/flags/uk.png"
        };
        const flag = flag_Image_Path[country];

        return new Statistic(pId, name, country, profilePicturePath, flag, wins, totalCredtis);
    }

    static copyConstructor(statistic) {
        if (statistic === null || statistic === undefined) return null;
        return Object.assign(new Statistic(), statistic);
    }



}