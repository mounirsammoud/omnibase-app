import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { environment } from 'src/environments/environment';
import { CertificationDto, CertificationFromFormationDto } from '../../models/certification/certification-dto';

@Injectable({
  providedIn: 'root'
})
export class CertificationService {

  private apiUrl = `${environment.apiUrl}/certifications`;
  private consultantApiUrl = `${environment.apiUrl}/consultants`;

  constructor(private http: HttpClient) {}

  getAll(): Observable<CertificationDto[]> {
    return this.http.get<CertificationDto[]>(this.apiUrl);
  }

  getById(id: number): Observable<CertificationDto> {
    return this.http.get<CertificationDto>(`${this.apiUrl}/${id}`);
  }

  create(dto: CertificationDto): Observable<CertificationDto> {
    return this.http.post<CertificationDto>(this.apiUrl, dto);
  }

  update(id: number, dto: CertificationDto): Observable<CertificationDto> {
    return this.http.put<CertificationDto>(`${this.apiUrl}/${id}`, dto);
  }

  delete(id: number): Observable<any> {
    return this.http.delete(`${this.apiUrl}/${id}`);
  }

  createFromFormation(dto: CertificationFromFormationDto): Observable<CertificationDto> {
    return this.http.post<CertificationDto>(`${this.apiUrl}/from-formation`, dto);
  }

  // Consultant-scoped methods
  getByConsultant(consultantId: number): Observable<CertificationDto[]> {
    return this.http.get<CertificationDto[]>(`${this.consultantApiUrl}/${consultantId}/certifications`);
  }

  createForConsultant(consultantId: number, dto: CertificationDto): Observable<CertificationDto> {
    return this.http.post<CertificationDto>(`${this.consultantApiUrl}/${consultantId}/certifications`, dto);
  }

  updateForConsultant(consultantId: number, certId: number, dto: CertificationDto): Observable<CertificationDto> {
    return this.http.put<CertificationDto>(`${this.consultantApiUrl}/${consultantId}/certifications/${certId}`, dto);
  }

  deleteForConsultant(consultantId: number, certId: number): Observable<any> {
    return this.http.delete(`${this.consultantApiUrl}/${consultantId}/certifications/${certId}`);
  }

  createFromFormationForConsultant(consultantId: number, dto: CertificationFromFormationDto): Observable<CertificationDto> {
    return this.http.post<CertificationDto>(`${this.consultantApiUrl}/${consultantId}/certifications/from-formation`, dto);
  }
}
