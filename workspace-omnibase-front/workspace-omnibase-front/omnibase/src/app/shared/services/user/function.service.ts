import { HttpClient } from "@angular/common/http";
import { Injectable } from "@angular/core";
import { environment } from "src/environments/environment";
@Injectable({
    providedIn: 'root'
})
export class FunctionService {
    URI = environment.apiUrl + '/functions';
    constructor(public httpClient: HttpClient) {
    }

    //  Get All
    getFunctions() {
        return this.httpClient.get(this.URI);
    }

    getFunctionsByCodes(codes: any) {
        const url = this.URI + '/codes/' + codes;
        console.log(url)
        return this.httpClient.get(url);
    }

    getFunctionsByCodesNotIn(codes: any) {
        const url = this.URI + '/codes-not-in' + '/' + codes;
        console.log(url)
        return this.httpClient.get(url);
    }


}


