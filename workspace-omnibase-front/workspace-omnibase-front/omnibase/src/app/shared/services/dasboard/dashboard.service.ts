import { HttpClient } from "@angular/common/http";
import { Injectable } from "@angular/core";
import { Observable } from "rxjs";
import { environment } from "src/environments/environment";

@Injectable({
    providedIn: 'root'
})
export class DasboardService {
    apiUrl = environment.apiUrl + '/kpi';
    constructor(public _http: HttpClient) {
    }

    // get Employee and Agency And Client count
    public getEmployeeAndAgencyAndClientCount(): Observable<any> {
        return this._http
            .get(this.apiUrl + '/summary/users-agencies-clients')
    }

     // get Employee count by function
    public getCountEmployeeFunction(): Observable<any> {
        return this._http
            .get(this.apiUrl + '/function/employee-count')
    }

     // get Employee count by agency
    public getCountEmployeeByAgency(): Observable<any> {
        return this._http
            .get(this.apiUrl + '/agencies/employee-count')
    }

     // get Consultant count by client
    public getCountConsultantByClient(): Observable<any> {
       return this._http
            .get(this.apiUrl + '/clients/consultant-count')
    }

      // get Consultant count by agency
      public getCountConsultantByAgency(): Observable<any> {
        return this._http
             .get(this.apiUrl + '/agencies/consultant-count')
     }

       // get Commerciaux count by agency
       public getPieCountClientByCommercial(): Observable<any> {
        return this._http
             .get(this.apiUrl + '/commerciaux/client-count')
     }


       // get Consultant count by skills
       public getCountConsultantBySkills(): Observable<any> {
        return this._http
             .get(this.apiUrl + '/consultants/skill-count')
     }
     
     // get Certification count by technology
     public getCountCertificationsByTechnology(): Observable<any> {
         return this._http
              .get(this.apiUrl + '/certifications/technology-count')
     }

     
    


}


