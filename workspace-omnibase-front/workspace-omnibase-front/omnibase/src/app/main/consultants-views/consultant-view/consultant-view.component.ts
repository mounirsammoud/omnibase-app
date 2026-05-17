import { Component, EventEmitter, OnInit, Output } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { MatDialog } from '@angular/material/dialog';
import { UserService } from 'src/app/shared/services/user/user.service';
import { FormationService } from 'src/app/shared/services/formation/formation.service';
import { CertificationService } from 'src/app/shared/services/certification/certification.service';
import { FormationDto } from 'src/app/shared/models/formation/formation-dto';
import { CertificationDto } from 'src/app/shared/models/certification/certification-dto';
import { FormationCreateViewComponent } from '../../formation-views/formation-create-view/formation-create-view.component';
import { CertificationCreateViewComponent } from '../../certification-views/certification-create-view/certification-create-view.component';
import { ActionsEnum } from 'src/app/shared/services/utils/enum/actions-enum';
import { NotifyService } from 'src/app/shared/services/notify/notify.service';

@Component({
    selector: 'app-consultant-view',
    templateUrl: './consultant-view.component.html',
    styleUrls: ['./consultant-view.component.css'],
    standalone: false
})
export class ConsultantViewComponent implements OnInit {
  userId: any;
  userSelected: any;
  photo: any;
  clients: any = [];

  // Tabs
  activeTab: 'skills' | 'formations' | 'certifications' = 'skills';

  // Formations
  formations: FormationDto[] = [];
  formationsLoading = false;

  // Certifications
  certifications: CertificationDto[] = [];
  certificationsLoading = false;

  @Output() private ratingUpdated = new EventEmitter();

  constructor(
    private activatedRoute: ActivatedRoute,
    private userService: UserService,
    private formationService: FormationService,
    private certificationService: CertificationService,
    private dialog: MatDialog,
    private notifyService: NotifyService
  ) {}

  ngOnInit(): void {
    this.userId = this.activatedRoute.snapshot.paramMap.get('id');
    this.getUserById(this.userId);
  }

  getUserById(idUser: any) {
    this.userService.getById(idUser).subscribe(result => {
      this.userSelected = result;
      this.photo = this.getPhotoUser(this.userSelected.id, this.userSelected.avatar);
    });
  }

  setActiveTab(tab: 'skills' | 'formations' | 'certifications') {
    this.activeTab = tab;
    if (tab === 'formations' && this.formations.length === 0) {
      this.loadFormations();
    }
    if (tab === 'certifications' && this.certifications.length === 0) {
      this.loadCertifications();
    }
  }

  // ==================== FORMATIONS ====================

  loadFormations() {
    this.formationsLoading = true;
    this.formationService.getByConsultant(this.userId).subscribe({
      next: (data) => {
        this.formations = data ?? [];
        this.formationsLoading = false;
      },
      error: () => { this.formationsLoading = false; }
    });
  }

  openAddFormation() {
    const ref = this.dialog.open(FormationCreateViewComponent, {
      width: '700px',
      data: { consultantId: this.userId }
    });
    ref.afterClosed().subscribe(result => {
      if (result === ActionsEnum.CONFIRM) {
        this.loadFormations();
      }
    });
  }

  openEditFormation(formation: FormationDto) {
    const ref = this.dialog.open(FormationCreateViewComponent, {
      width: '700px',
      data: { formation, consultantId: this.userId }
    });
    ref.afterClosed().subscribe(result => {
      if (result === ActionsEnum.CONFIRM) {
        this.loadFormations();
      }
    });
  }

  deleteFormation(formation: FormationDto) {
    if (!confirm(`Supprimer la formation "${formation.titre}" ?`)) return;
    this.formationService.deleteForConsultant(this.userId, formation.id!).subscribe({
      next: () => {
        this.notifyService.openSnackBar('Formation supprimée', false);
        this.loadFormations();
      },
      error: () => {}
    });
  }

  generateCertificationFromFormation(formation: FormationDto) {
    const ref = this.dialog.open(CertificationCreateViewComponent, {
      width: '700px',
      data: {
        fromFormation: true,
        formationId: formation.id,
        formationTitre: formation.titre,
        organisme: formation.organisme,
        participants: [{ id: this.userId, fullName: this.userSelected?.fullName }]
      }
    });
    ref.afterClosed().subscribe(result => {
      if (result === ActionsEnum.CONFIRM) {
        this.loadCertifications();
      }
    });
  }

  // ==================== CERTIFICATIONS ====================

  loadCertifications() {
    this.certificationsLoading = true;
    this.certificationService.getByConsultant(this.userId).subscribe({
      next: (data) => {
        this.certifications = data ?? [];
        this.certificationsLoading = false;
      },
      error: () => { this.certificationsLoading = false; }
    });
  }

  openAddCertification() {
    const ref = this.dialog.open(CertificationCreateViewComponent, {
      width: '700px',
      data: {
        consultantId: this.userId,
        consultantFullName: this.userSelected?.fullName
      }
    });
    ref.afterClosed().subscribe(result => {
      if (result === ActionsEnum.CONFIRM) {
        this.loadCertifications();
      }
    });
  }

  openEditCertification(certification: CertificationDto) {
    const ref = this.dialog.open(CertificationCreateViewComponent, {
      width: '700px',
      data: { certification, consultantId: this.userId }
    });
    ref.afterClosed().subscribe(result => {
      if (result === ActionsEnum.CONFIRM) {
        this.loadCertifications();
      }
    });
  }

  deleteCertification(certification: CertificationDto) {
    if (!confirm(`Supprimer la certification "${certification.nom}" ?`)) return;
    this.certificationService.deleteForConsultant(this.userId, certification.id!).subscribe({
      next: () => {
        this.notifyService.openSnackBar('Certification supprimée', false);
        this.loadCertifications();
      },
      error: () => {}
    });
  }

  // ==================== UTILS ====================

  onRatingChanged(rating: number) {}

  getPhotoUser(idUser: String, avatar: String): any {
    if (avatar) {
      return this.userService.getPhoto(idUser, avatar);
    }
    return null;
  }

  getStatutClass(statut: string): string {
    switch (statut) {
      case 'PLANIFIEE': return 'statut-planifiee';
      case 'EN_COURS': return 'statut-en-cours';
      case 'TERMINEE': return 'statut-terminee';
      case 'ANNULEE': return 'statut-annulee';
      case 'VALIDE': return 'statut-valide';
      case 'EXPIREE': return 'statut-expiree';
      case 'EN_ATTENTE': return 'statut-en-attente';
      default: return '';
    }
  }
}
