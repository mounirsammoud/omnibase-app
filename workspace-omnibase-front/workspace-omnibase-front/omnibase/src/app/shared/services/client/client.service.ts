import { HttpClient } from "@angular/common/http";
import { Injectable } from "@angular/core";
import { Client } from "src/app/models/client/client";
import { environment } from "src/environments/environment";

@Injectable({
    providedIn: 'root'
})
export class ClientService {

    URI = environment.apiUrl + '/clients';
    constructor(public httpClient: HttpClient) {
    }

    
    //  Get All
    getClients() {
        return this.httpClient.get(this.URI);
    }

    // get client by id
    getById(id: any) {
        const url = this.URI +'/'+id;
        return this.httpClient.get(url);
    }

    createClient(client: Client) {
        return this.httpClient.post<Client>(this.URI, client, {
            observe: 'response',
            responseType: 'json'
        });
    }

    updateClient(client: Client) {
        return this.httpClient.put<Client>(this.URI+"/"+client.id, client, {
            observe: 'response',
            responseType: 'json'
        });
    }

    deleteClient(clientId: number) {
        const url = this.URI +'/'+clientId;
        return this.httpClient.delete(url);
    }

    getLogo(filename: any, clientId?: number) {
        const url = this.URI+'/'+clientId+'/'+filename;
        return url;
    }
}


