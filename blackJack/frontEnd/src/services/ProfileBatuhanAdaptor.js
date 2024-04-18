import {ProfilesBatuhan} from "@/models/ProfilesBatuhan";
export class ProfileBatuhanAdaptor {
    resourcesUrl;   // the URL of the statistics resource endpoint
    constructor(resourcesUrl) {
        this.resourcesUrl = resourcesUrl;
        console.log("Created profilebatuhanAdaptor for " + resourcesUrl);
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
        console.log('ProfileBatuhanAdaptor.asyncFindAll()...');
        const profiles = await this.fetchJson(this.resourcesUrl);
        return profiles?.map(p => ProfilesBatuhan.copyConstructor(p));
    }
    async asyncFindById(id) {
        console.log('ProfileBatuhanAdaptor.asyncFindById()...');
        return await this.fetchJson(`${this.resourcesUrl}/${id}`);
    }
    async asyncCreate(profileData) {
        const response = await fetch(`${this.resourcesUrl}/create`, {
            method: 'POST',
            headers: {
                'Content-Type': 'application/json',
            },
            body: JSON.stringify(profileData)
        });
        if (response.ok) {
            return await response.json();
        } else {
            console.log(response, !response.bodyUsed ? await response.text() : "");
            return null;
        }
    }
    async asyncUpdate(id, updatedData) {
        const response = await fetch(`${this.resourcesUrl}/update/${id}`, {
            method: 'PUT',
            headers: {
                'Content-Type': 'application/json',
            },
            body: JSON.stringify(updatedData)
        });
        if (response.ok) {
            return await response.json();
        } else {
            console.log(response, !response.bodyUsed ? await response.text() : "");
            return null;
        }
    }

    async asyncDeleteById(id) {
        const response = await fetch(`${this.resourcesUrl}/delete/${id}`, {
            method: 'DELETE'
        });
        if (response.ok) {
            return await response.json();
        } else {
            console.log(response, !response.bodyUsed ? await response.text() : "");
            return null;
        }
    }

}
