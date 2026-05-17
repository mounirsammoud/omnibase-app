import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { environment } from 'src/environments/environment';

@Injectable({
  providedIn: 'root'
})
export class AdminService {

  constructor(private _http: HttpClient) { }

  apiUrl = environment.apiUrl;


/***  Skill */

  public getAllSkillType(): Observable<any> {
    return this._http
      .get(this.apiUrl + '/skills');
  }

  public createSkill(skillData: any): Observable<any> {
    return this._http
      .post(this.apiUrl + '/skills', skillData)
  }


  public updateSkill(skillData: any): Observable<any> {
    return this._http
      .put(this.apiUrl + '/skills/'+skillData.id, skillData);
  }

  public deleteSkill(skillId: number): Observable<any> {
    return this._http
      .delete(this.apiUrl + '/skills/'+skillId);
  }
  

  /***********  Adresse  ***********/

  public getAllAdresse(): Observable<any> {
    return this._http
      .get(this.apiUrl + '/address');
  }

  /***********  functions  ***********/

  public getAllFunction(): Observable<any> {
    return this._http
      .get(this.apiUrl + '/functions');
  }

  public createFunction(fonctionData: any): Observable<any> {
    return this._http
      .post(this.apiUrl + '/functions', fonctionData)
  }

  public updateFunction(fonctionData: any): Observable<any> {
    return this._http
      .put(this.apiUrl + '/functions/'+fonctionData.id, fonctionData);
  }

  public deleteFunction(fonctionId: number): Observable<any> {
    return this._http
      .delete(this.apiUrl + '/functions/'+fonctionId);
  }
  


/***  Agency */

public getAllAgency(): Observable<any> {
  return this._http
    .get(this.apiUrl + '/agency');
}

public createAgency(agencyData: any): Observable<any> {
  return this._http
    .post(this.apiUrl + '/agency', agencyData)
}


public updateAgency(agencyData: any): Observable<any> {
  return this._http
    .put(this.apiUrl + '/agency/'+agencyData.id, agencyData);
}

public deleteAgency(agencyId: number): Observable<any> {
  return this._http
    .delete(this.apiUrl + '/agency/'+agencyId);
}


}


