import { HttpClient } from "@angular/common/http";
import { Injectable } from "@angular/core";
import { environment } from "src/environments/environment";
@Injectable({
    providedIn: 'root'
})
export class SkillService{
    URI = environment.apiUrl + '/skills';
    constructor(public httpClient: HttpClient) {
    }

      getSkills() {
        return this.httpClient.get(this.URI);
    }
}


