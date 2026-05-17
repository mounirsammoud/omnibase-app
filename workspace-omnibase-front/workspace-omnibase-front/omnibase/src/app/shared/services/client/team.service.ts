import { HttpClient } from "@angular/common/http";
import { Injectable } from "@angular/core";
import { Team } from "src/app/models/client/team";
import { environment } from "src/environments/environment";

@Injectable({
    providedIn: 'root'
})
export class TeamService {
    URI = environment.apiUrl + '/teams';
    constructor(public httpClient: HttpClient) {
    }

    //  Get All
    getTeams(id: any) {
        const url = this.URI +'/'+id;
        return this.httpClient.get(url);
    }
}


