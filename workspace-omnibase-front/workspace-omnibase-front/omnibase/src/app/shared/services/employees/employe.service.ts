import { HttpClient } from "@angular/common/http";
import { Injectable } from "@angular/core";
import { Observable } from "rxjs";
import { environment } from "src/environments/environment";
import { StorageService } from "../storage/storage.service";
import { Employe } from "../../models/employe/employe";

@Injectable({
    providedIn: 'root'
})
export class EmployeService {

    URI = environment.apiUrl + '/direction';
    apiUrl =  environment.apiUrl;

    constructor(public httpClient: HttpClient,
        private _storageService: StorageService) {
    }

    //  Get All
    getFunctionWithoutConsultants(_names: any) {
        const url = this.URI +'/functions-without-consultants'+'/'+_names;
        return this.httpClient.get(url);
    }

    // get Employe by id
    getById(id: any) {
        const url = this.URI + '/' + id;
        return this.httpClient.get(url);
    }

    // Save Employe
    createEmploye(employe: Employe) {
        return this.httpClient.post<Employe>(this.URI, employe, {
            observe: 'response',
            responseType: 'json'
        });
    }

    updateEmploye(Employe: Employe): Observable<any> {
        return this.httpClient
          .put(this.URI + '/'+Employe.id, Employe);
      }

    // delete Employe
    deleteEmploye(employeId: Employe) {
        const url = this.URI + '/' + employeId;
        return this.httpClient.delete(url);
    }

    getPhoto(idEmploye: String, avatar: String) {
        const url = this.URI + '/' + idEmploye + '/' + avatar;
        return url;
    }

}


