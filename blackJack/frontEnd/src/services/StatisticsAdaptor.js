import {Statistic} from "@/models/statistics";

export class StatisticsAdaptor {
    resourcesUrl;   // the URL of the statistics resource endpoint
    constructor(resourcesUrl) {
        this.resourcesUrl = resourcesUrl;
        console.log("Created StatisticsAdaptor for " + resourcesUrl);
    }

    async fetchJson(url, options = null) {
        let response = await fetch(url, options)
        if (response.ok) {
            return await response.json();
        } else {
            console.log(response, !response.bodyUsed ? await response.text() : "");
            return null;
        }
    }
    async asyncFindAll() {
        console.log('StatisticsAdaptor.asyncFindAll()...');
        const statistics = await this.fetchJson(this.resourcesUrl);
        return statistics?.map(s => Statistic.copyConstructor(s));
    }

    async asyncFindById(id) {
        console.log('StatisticsAdaptor.asyncFindById()...');
        return await this.fetchJson(`${this.resourcesUrl}/${id}`);
    }
    async uploadImage(formData) {
        const response = await fetch(`${this.resourcesUrl}/upload`, {
            method: 'POST',
            body: formData
        });
        if (response.ok) {
            return await response.json();
        } else {
            console.log(response, !response.bodyUsed ? await response.text() : "");
            return null;
        }
    }


}
