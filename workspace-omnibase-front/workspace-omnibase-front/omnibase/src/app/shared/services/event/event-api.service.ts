import { HttpClient, HttpErrorResponse } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable, catchError, throwError } from 'rxjs';
import { environment } from 'src/environments/environment';


@Injectable({
  providedIn: 'root'
})
export class EventApiService {

  constructor(private _http: HttpClient) { }

  apiUrl = environment.apiUrl;
  /** Begin Event */

  
  public createEvent(eventData: any): Observable<any> {
    return this._http
      .post(this.apiUrl + '/events', eventData)
  }


  public updateEvent(eventData: any): Observable<any> {
    return this._http
      .put(this.apiUrl + '/events/'+eventData.id, eventData);
  }

  public getAllEvent(): Observable<any> {
    return this._http
      .get(this.apiUrl + '/events');
  }

  public getAllEventById(userId: number): Observable<any> {
    return this._http
      .get(this.apiUrl + '/events/'+userId);
  }

  /** End Event */



  /** Begin EventType */

  public createEventType(eventTypeData: any): Observable<any> {
    return this._http
      .post(this.apiUrl + '/event-type', eventTypeData);
  }

  public getAllEventType(): Observable<any> {
    return this._http
      .get(this.apiUrl + '/event-type');
  }

  /** End EventType */

  /** getUserEventByIdEvent  */
  public getUserEventByIdEvent(idEvent: number): Observable<any> {
    return this._http
      .get(this.apiUrl + '/user-event/'+idEvent);
  }


}


