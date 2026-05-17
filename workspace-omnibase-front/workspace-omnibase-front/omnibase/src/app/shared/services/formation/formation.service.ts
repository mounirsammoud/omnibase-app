import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { environment } from 'src/environments/environment';
import { FormationDto } from '../../models/formation/formation-dto';

@Injectable({
  providedIn: 'root'
})
export class FormationService {

  private apiUrl = `${environment.apiUrl}/formations`;
  private consultantApiUrl = `${environment.apiUrl}/consultants`;

  constructor(private http: HttpClient) {}

  getAll(): Observable<FormationDto[]> {
    return this.http.get<FormationDto[]>(this.apiUrl);
  }

  getById(id: number): Observable<FormationDto> {
    return this.http.get<FormationDto>(`${this.apiUrl}/${id}`);
  }

  create(dto: FormationDto): Observable<FormationDto> {
    return this.http.post<FormationDto>(this.apiUrl, dto);
  }

  update(id: number, dto: FormationDto): Observable<FormationDto> {
    return this.http.put<FormationDto>(`${this.apiUrl}/${id}`, dto);
  }

  delete(id: number): Observable<any> {
    return this.http.delete(`${this.apiUrl}/${id}`);
  }

  // Consultant-scoped methods
  getByConsultant(consultantId: number): Observable<FormationDto[]> {
    return this.http.get<FormationDto[]>(`${this.consultantApiUrl}/${consultantId}/formations`);
  }

  createForConsultant(consultantId: number, dto: FormationDto): Observable<FormationDto> {
    return this.http.post<FormationDto>(`${this.consultantApiUrl}/${consultantId}/formations`, dto);
  }

  updateForConsultant(consultantId: number, formationId: number, dto: FormationDto): Observable<FormationDto> {
    return this.http.put<FormationDto>(`${this.consultantApiUrl}/${consultantId}/formations/${formationId}`, dto);
  }

  deleteForConsultant(consultantId: number, formationId: number): Observable<any> {
    return this.http.delete(`${this.consultantApiUrl}/${consultantId}/formations/${formationId}`);
  }
}
