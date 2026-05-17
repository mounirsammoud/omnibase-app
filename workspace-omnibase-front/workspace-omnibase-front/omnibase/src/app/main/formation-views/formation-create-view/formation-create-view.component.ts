import { Component, Inject, OnInit } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';
import { MAT_DIALOG_DATA, MatDialogRef } from '@angular/material/dialog';
import { FormationDto, TYPE_FORMATION_OPTIONS, STATUT_FORMATION_OPTIONS } from 'src/app/shared/models/formation/formation-dto';
import { FormationService } from 'src/app/shared/services/formation/formation.service';
import { NotifyService } from 'src/app/shared/services/notify/notify.service';
import { MessageEnum } from 'src/app/shared/services/utils/enum/message-enum';
import { ActionsEnum } from 'src/app/shared/services/utils/enum/actions-enum';
import { MyErrorStateMatcher } from 'src/app/shared/services/utils/error-matcher/my-error-state-matcher';
import { UserService } from 'src/app/shared/services/user/user.service';
import { FonctionEnum } from 'src/app/shared/services/utils/enum/fonction-enum';

@Component({
  selector: 'app-formation-create-view',
  templateUrl: './formation-create-view.component.html',
  styleUrls: ['./formation-create-view.component.css'],
  standalone: false
})
export class FormationCreateViewComponent implements OnInit {

  isLoading = false;
  isEdit = false;
  matcher = new MyErrorStateMatcher();
  typeOptions = TYPE_FORMATION_OPTIONS;
  statutOptions = STATUT_FORMATION_OPTIONS;
  consultantList: any[] = [];

  formControl = new FormGroup({
    id: new FormControl<number | null>(null),
    titre: new FormControl('', [Validators.required]),
    description: new FormControl(''),
    organisme: new FormControl(''),
    lieu: new FormControl(''),
    dateDebut: new FormControl<string | null>(null, [Validators.required]),
    dateFin: new FormControl<string | null>(null, [Validators.required]),
    typeFormation: new FormControl('', [Validators.required]),
    statut: new FormControl('', [Validators.required]),
    participantIds: new FormControl<number[]>([]),
  });

  constructor(
    public dialogRef: MatDialogRef<FormationCreateViewComponent>,
    @Inject(MAT_DIALOG_DATA) public data: any,
    private formationService: FormationService,
    private notifyService: NotifyService,
    private userService: UserService
  ) {}

  ngOnInit(): void {
    this.loadConsultants();
    if (this.data && this.data.formation) {
      this.isEdit = true;
      this.mapToForm(this.data.formation);
    } else if (this.data?.consultantId) {
      // Pre-select the consultant as a participant
      const existing = this.formControl.controls.participantIds.value ?? [];
      if (!existing.includes(this.data.consultantId)) {
        this.formControl.controls.participantIds.setValue([...existing, this.data.consultantId]);
      }
    }

    this.formControl.get('dateDebut')?.valueChanges.subscribe(() => this.calculateStatus());
    this.formControl.get('dateFin')?.valueChanges.subscribe(() => this.calculateStatus());
  }

  calculateStatus(): void {
    const currentStatut = this.formControl.get('statut')?.value;
    if (currentStatut === 'ANNULEE') {
      return;
    }

    const dateDebutVal = this.formControl.get('dateDebut')?.value;
    const dateFinVal = this.formControl.get('dateFin')?.value;

    if (dateDebutVal && dateFinVal) {
      const now = new Date();
      now.setHours(0, 0, 0, 0);
      const debut = new Date(dateDebutVal);
      const fin = new Date(dateFinVal);

      if (now < debut) {
        this.formControl.get('statut')?.setValue('PLANIFIEE');
      } else if (now > fin) {
        this.formControl.get('statut')?.setValue('TERMINEE');
      } else {
        this.formControl.get('statut')?.setValue('EN_COURS');
      }
    }
  }

  private mapToForm(f: FormationDto): void {
    this.formControl.patchValue({
      id: f.id ?? null,
      titre: f.titre ?? '',
      description: f.description ?? '',
      organisme: f.organisme ?? '',
      lieu: f.lieu ?? '',
      dateDebut: f.dateDebut ?? null,
      dateFin: f.dateFin ?? null,
      typeFormation: f.typeFormation ?? '',
      statut: f.statut ?? '',
      participantIds: f.participantIds ?? [],
    });
  }

  loadConsultants(): void {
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
    const dto: FormationDto = {
      ...this.formControl.value as FormationDto,
    };

    if (this.isEdit && dto.id) {
      this.isLoading = true;
      this.formationService.update(dto.id, dto).subscribe({
        next: () => {
          this.isLoading = false;
          this.notifyService.openSnackBar(MessageEnum.Success, false);
          this.dialogRef.close(ActionsEnum.CONFIRM);
        },
        error: () => { this.isLoading = false; }
      });
    } else {
      this.isLoading = true;
      this.formationService.create(dto).subscribe({
        next: () => {
          this.isLoading = false;
          this.notifyService.openSnackBar(MessageEnum.Success, false);
          this.dialogRef.close(ActionsEnum.CONFIRM);
        },
        error: () => { this.isLoading = false; }
      });
    }
  }

  onCancel(): void {
    this.dialogRef.close();
  }

  isDateRangeInvalid(): boolean {
    const debut = this.formControl.get('dateDebut')?.value;
    const fin = this.formControl.get('dateFin')?.value;
    if (!debut || !fin) {
      return false;
    }
    return fin < debut;
  }
}
