import { Component, Inject, OnInit } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';
import { MAT_DIALOG_DATA as MAT_DIALOG_DATA, MatDialog as MatDialog, MatDialogRef as MatDialogRef } from '@angular/material/dialog';
import { MatSnackBarHorizontalPosition as MatSnackBarHorizontalPosition, MatSnackBarVerticalPosition as MatSnackBarVerticalPosition } from '@angular/material/snack-bar';
import { AdminService } from 'src/app/shared/services/admin/admin.service';
import { AdminFormGroupMapperService } from 'src/app/shared/services/admin/mapper/admin-mapper.service';
import { NotifyService } from 'src/app/shared/services/notify/notify.service';
import { ActionsEnum } from 'src/app/shared/services/utils/enum/actions-enum';
import { MessageEnum } from 'src/app/shared/services/utils/enum/message-enum';
import { MyErrorStateMatcher } from 'src/app/shared/services/utils/error-matcher/my-error-state-matcher';
import { GestionFonctionsCreateComponent } from '../../gestion-fonctions/gestion-fonctions-create/gestion-fonctions-create.component';

@Component({
    selector: 'app-gestion-agences-create',
    templateUrl: './gestion-agences-create.component.html',
    styleUrls: ['./gestion-agences-create.component.css'],
    standalone: false
})
export class GestionAgencesCreateComponent implements OnInit {
  registerForm!: FormGroup;
  submitted = false;
  isLoading = false;
  matcher = new MyErrorStateMatcher();
  horizontalPosition: MatSnackBarHorizontalPosition = 'right';
  verticalPosition: MatSnackBarVerticalPosition = 'top';
  formControl = new FormGroup({
    name: new FormControl('', [Validators.required]),
    portable: new FormControl('', [Validators.required]),
    address: new FormControl('', [Validators.required]),
  });
  constructor(@Inject(MAT_DIALOG_DATA) public data: any,
    public dialogRef: MatDialogRef<GestionFonctionsCreateComponent>,
    private _adminService: AdminService,
    private _notifyService: NotifyService,
    private _adminFormGroupMapperService: AdminFormGroupMapperService) { }

  ngOnInit(): void {
    this.formControl = this.data.formGroupMapper
      ? this.data.formGroupMapper
      : this._adminFormGroupMapperService.formGroupMapperAgency();;
  }


  onSubmit() {
    // stop here if form is invalid
    if (this.formControl.invalid) {
      return;
    }
    if (!this.data.formGroupMapper) {
      this.createAgency();
    } else {
      this.updateAgency();
    }
    this.dialogRef.close(ActionsEnum.CONFIRM);
  }

  /**  Create Agency */
  createAgency() {
    this.isLoading = true;
    this._adminService.createAgency(this.formControl.value)
      .subscribe({
        next: () => {
          this._notifyService.openSnackBar(MessageEnum.Success, false);
          this.isLoading = false;
        },
        error: (resp) => {
          this.isLoading = false;
        }
      });

  }

  /**  Update Agency */

  updateAgency() {
    this.isLoading = true;
    this._adminService.updateAgency(this.formControl.value)
      .subscribe({
        next: (resp) => {
          this._notifyService.openSnackBar(MessageEnum.Success, false);
          this.isLoading = false;
        },
        error: (resp) => {
          this.isLoading = false;
        }
      });
  }

}

