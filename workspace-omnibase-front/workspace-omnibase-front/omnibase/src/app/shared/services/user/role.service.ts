
import { HttpClient } from "@angular/common/http";
import { Injectable } from "@angular/core";
import { environment } from "src/environments/environment";
@Injectable({
    providedIn: 'root'
})
export class RoleService{
    URI = environment.apiUrl + '/roles';
    constructor(public httpClient: HttpClient) {
    }

      //  Get All
      getRoles() {
        return this.httpClient.get(this.URI);
    }
}


