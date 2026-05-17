import { Component, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { CertificationDto } from 'src/app/shared/models/certification/certification-dto';
import { CertificationService } from 'src/app/shared/services/certification/certification.service';

@Component({
  selector: 'app-certification-detail-view',
  templateUrl: './certification-detail-view.component.html',
  styleUrls: ['./certification-detail-view.component.css'],
  standalone: false
})
export class CertificationDetailViewComponent implements OnInit {

  certification: CertificationDto | null = null;
  isLoading = false;

  constructor(
    private route: ActivatedRoute,
    private certificationService: CertificationService
  ) {}

  ngOnInit(): void {
    const id = this.route.snapshot.paramMap.get('id');
    if (id) {
      this.isLoading = true;
      this.certificationService.getById(Number(id)).subscribe({
        next: (resp) => {
          this.certification = resp;
          this.isLoading = false;
        },
        error: () => { this.isLoading = false; }
      });
    }
  }

  getStatutLabel(value: string | undefined): string {
    const map: Record<string, string> = {
      VALIDE: 'Valide', EXPIREE: 'Expirée', EN_ATTENTE: 'En attente', ANNULEE: 'Annulée'
    };
    return value ? (map[value] ?? value) : '-';
  }

  getStatutColor(statut: string | undefined): string {
    const map: Record<string, string> = {
      VALIDE: '#3a7d44', EXPIREE: '#c0392b', EN_ATTENTE: '#e6a817', ANNULEE: '#666'
    };
    return statut ? (map[statut] ?? '#666') : '#666';
  }
}
