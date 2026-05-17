import { Component, Inject, OnInit } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';
import { MAT_DIALOG_DATA, MatDialogRef } from '@angular/material/dialog';
import { CertificationDto, STATUT_CERTIFICATION_OPTIONS } from 'src/app/shared/models/certification/certification-dto';
import { CertificationService } from 'src/app/shared/services/certification/certification.service';
import { NotifyService } from 'src/app/shared/services/notify/notify.service';
import { MessageEnum } from 'src/app/shared/services/utils/enum/message-enum';
import { ActionsEnum } from 'src/app/shared/services/utils/enum/actions-enum';
import { MyErrorStateMatcher } from 'src/app/shared/services/utils/error-matcher/my-error-state-matcher';
import { UserService } from 'src/app/shared/services/user/user.service';
import { FonctionEnum } from 'src/app/shared/services/utils/enum/fonction-enum';

@Component({
  selector: 'app-certification-create-view',
  templateUrl: './certification-create-view.component.html',
  styleUrls: ['./certification-create-view.component.css'],
  standalone: false
})
export class CertificationCreateViewComponent implements OnInit {

  isLoading = false;
  isEdit = false;
  isFromFormation = false;
  matcher = new MyErrorStateMatcher();
  statutOptions = STATUT_CERTIFICATION_OPTIONS;
  consultantList: any[] = [];

  formControl = new FormGroup({
    id: new FormControl<number | null>(null),
    nom: new FormControl('', [Validators.required]),
    organisme: new FormControl(''),
    dateObtention: new FormControl<string | null>(null, [Validators.required]),
    dateExpiration: new FormControl<string | null>(null),
    statut: new FormControl('', [Validators.required]),
    consultantId: new FormControl<number | null>(null, [Validators.required]),
    formationId: new FormControl<number | null>(null),
    formationTitre: new FormControl(''),
  });

  constructor(
    public dialogRef: MatDialogRef<CertificationCreateViewComponent>,
    @Inject(MAT_DIALOG_DATA) public data: any,
    private certificationService: CertificationService,
    private notifyService: NotifyService,
    private userService: UserService
  ) {}

  ngOnInit(): void {
    if (this.data?.certification) {
      // Edit mode
      this.isEdit = true;
      this.mapToForm(this.data.certification);
      this.loadAllConsultants();
    } else if (this.data?.fromFormation) {
      // From formation mode
      this.isFromFormation = true;
      this.formControl.patchValue({
        formationId: this.data.formationId,
        formationTitre: this.data.formationTitre,
        organisme: this.data.organisme || '',
        statut: 'VALIDE',
        consultantId: this.data.consultantId ?? null,
      });
      this.consultantList = this.data.participants || [];
    } else if (this.data?.consultantId) {
      // Called from consultant profile — pre-fill consultant, hide picker
      this.formControl.patchValue({ consultantId: this.data.consultantId });
      // Use a single-item list so the select shows the right name
      this.consultantList = [{
        id: this.data.consultantId,
        fullName: this.data.consultantFullName || ('Consultant #' + this.data.consultantId)
      }];
    } else {
      this.loadAllConsultants();
    }

    this.formControl.get('dateObtention')?.valueChanges.subscribe(() => this.calculateStatus());
    this.formControl.get('dateExpiration')?.valueChanges.subscribe(() => this.calculateStatus());
  }

  calculateStatus(): void {
    const currentStatut = this.formControl.get('statut')?.value;
    if (currentStatut === 'ANNULEE') {
      return;
    }

    const dateObtentionVal = this.formControl.get('dateObtention')?.value;
    const dateExpirationVal = this.formControl.get('dateExpiration')?.value;

    if (dateObtentionVal) {
      const now = new Date();
      now.setHours(0, 0, 0, 0);
      const obtention = new Date(dateObtentionVal);

      if (now < obtention) {
        this.formControl.get('statut')?.setValue('EN_ATTENTE');
      } else if (dateExpirationVal && now > new Date(dateExpirationVal)) {
        this.formControl.get('statut')?.setValue('EXPIREE');
      } else {
        this.formControl.get('statut')?.setValue('VALIDE');
      }
    }
  }

  private mapToForm(c: CertificationDto): void {
    this.formControl.patchValue({
      id: c.id ?? null,
      nom: c.nom ?? '',
      organisme: c.organisme ?? '',
      dateObtention: c.dateObtention ?? null,
      dateExpiration: c.dateExpiration ?? null,
      statut: c.statut ?? '',
      consultantId: c.consultantId ?? null,
      formationId: c.formationId ?? null,
      formationTitre: c.formationTitre ?? '',
    });
  }

  loadAllConsultants(): void {
    const functions = [FonctionEnum.CONSULTANT, FonctionEnum.CTO];
    this.userService.getUsersByFunction(functions).subscribe({
      next: (resp: any) => { this.consultantList = resp ?? []; },
      error: () => { this.consultantList = []; }
    });
  }

  onSubmit(): void {
    if (this.formControl.invalid) {
      return;
    }

    if (this.isFromFormation) {
      this.createFromFormation();
    } else if (this.isEdit && this.formControl.value.id) {
      this.updateCertification();
    } else {
      this.createCertification();
    }
  }

  private createFromFormation(): void {
    this.isLoading = true;
    const val = this.formControl.value;
    this.certificationService.createFromFormation({
      formationId: val.formationId!,
      consultantId: val.consultantId!,
      nom: val.nom!,
      organisme: val.organisme || undefined,
      dateObtention: val.dateObtention || undefined,
      dateExpiration: val.dateExpiration || undefined,
      statut: val.statut || undefined,
    }).subscribe({
      next: () => {
        this.isLoading = false;
        this.notifyService.openSnackBar('Certification générée avec succès', false);
        this.dialogRef.close(ActionsEnum.CONFIRM);
      },
      error: () => { this.isLoading = false; }
    });
  }

  private createCertification(): void {
    this.isLoading = true;
    const dto = this.formControl.value as CertificationDto;
    this.certificationService.create(dto).subscribe({
      next: () => {
        this.isLoading = false;
        this.notifyService.openSnackBar(MessageEnum.Success, false);
        this.dialogRef.close(ActionsEnum.CONFIRM);
      },
      error: () => { this.isLoading = false; }
    });
  }

  private updateCertification(): void {
    this.isLoading = true;
    const dto = this.formControl.value as CertificationDto;
    this.certificationService.update(dto.id!, dto).subscribe({
      next: () => {
        this.isLoading = false;
        this.notifyService.openSnackBar(MessageEnum.Success, false);
        this.dialogRef.close(ActionsEnum.CONFIRM);
      },
      error: () => { this.isLoading = false; }
    });
  }

  onCancel(): void {
    this.dialogRef.close();
  }

  isDateRangeInvalid(): boolean {
    const obtention = this.formControl.get('dateObtention')?.value;
    const expiration = this.formControl.get('dateExpiration')?.value;
    if (!obtention || !expiration) {
      return false;
    }
    return expiration < obtention;
  }
}
