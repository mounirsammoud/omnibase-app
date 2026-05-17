import { Component, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { MatDialog } from '@angular/material/dialog';
import { FormationDto } from 'src/app/shared/models/formation/formation-dto';
import { FormationService } from 'src/app/shared/services/formation/formation.service';
import { CertificationCreateViewComponent } from '../../certification-views/certification-create-view/certification-create-view.component';
import { ActionsEnum } from 'src/app/shared/services/utils/enum/actions-enum';
import { NotifyService } from 'src/app/shared/services/notify/notify.service';

@Component({
  selector: 'app-formation-detail-view',
  templateUrl: './formation-detail-view.component.html',
  styleUrls: ['./formation-detail-view.component.css'],
  standalone: false
})
export class FormationDetailViewComponent implements OnInit {

  formation: FormationDto | null = null;
  isLoading = false;

  constructor(
    private route: ActivatedRoute,
    private formationService: FormationService,
    private dialog: MatDialog,
    private notifyService: NotifyService
  ) {}

  ngOnInit(): void {
    const id = this.route.snapshot.paramMap.get('id');
    if (id) {
      this.isLoading = true;
      this.formationService.getById(Number(id)).subscribe({
        next: (resp) => {
          this.formation = resp;
          this.isLoading = false;
        },
        error: () => { this.isLoading = false; }
      });
    }
  }

  getTypeLabel(value: string | undefined): string {
    const map: Record<string, string> = {
      INTERNE: 'Interne', EXTERNE: 'Externe', EN_LIGNE: 'En ligne', PRESENTIEL: 'Présentiel'
    };
    return value ? (map[value] ?? value) : '-';
  }

  getStatutLabel(value: string | undefined): string {
    const map: Record<string, string> = {
      PLANIFIEE: 'Planifiée', EN_COURS: 'En cours', TERMINEE: 'Terminée', ANNULEE: 'Annulée'
    };
    return value ? (map[value] ?? value) : '-';
  }

  onGenerateCertification(): void {
    if (!this.formation) return;

    const dialogRef = this.dialog.open(CertificationCreateViewComponent, {
      width: '700px',
      maxHeight: '90vh',
      data: {
        fromFormation: true,
        formationId: this.formation.id,
        formationTitre: this.formation.titre,
        organisme: this.formation.organisme,
        participants: this.formation.participants?.map(p => ({
          id: p.id,
          fullName: p.fullName,
        })) || [],
      },
      panelClass: 'custom-modalbox'
    });
    dialogRef.afterClosed().subscribe(result => {
      if (result === ActionsEnum.CONFIRM) {
        // Optionally reload or show message
      }
    });
  }
}
