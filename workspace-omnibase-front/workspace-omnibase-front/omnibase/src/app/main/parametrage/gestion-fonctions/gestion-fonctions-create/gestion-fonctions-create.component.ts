import { Component, Inject, OnInit } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';
import { MAT_DIALOG_DATA as MAT_DIALOG_DATA, MatDialog as MatDialog, MatDialogRef as MatDialogRef } from '@angular/material/dialog';
import { MatSnackBarHorizontalPosition as MatSnackBarHorizontalPosition, MatSnackBarVerticalPosition as MatSnackBarVerticalPosition } from '@angular/material/snack-bar';
import { ConfirmModalComponent } from 'src/app/shared/@component/confirm-modal/confirm-modal.component';
import { AdminService } from 'src/app/shared/services/admin/admin.service';
import { AdminFormGroupMapperService } from 'src/app/shared/services/admin/mapper/admin-mapper.service';
import { NotifyService } from 'src/app/shared/services/notify/notify.service';
import { ActionsEnum } from 'src/app/shared/services/utils/enum/actions-enum';
import { MessageEnum } from 'src/app/shared/services/utils/enum/message-enum';
import { MyErrorStateMatcher } from 'src/app/shared/services/utils/error-matcher/my-error-state-matcher';

@Component({
    selector: 'app-gestion-fonctions-create',
    templateUrl: './gestion-fonctions-create.component.html',
    styleUrls: ['./gestion-fonctions-create.component.css'],
    standalone: false
})
export class GestionFonctionsCreateComponent implements OnInit {
  registerForm!: FormGroup;
  submitted = false;
  isLoading = false;
  matcher = new MyErrorStateMatcher();
  horizontalPosition: MatSnackBarHorizontalPosition = 'right';
  verticalPosition: MatSnackBarVerticalPosition = 'top';
  formControl = new FormGroup({
    code: new FormControl('', [Validators.required]),
    name: new FormControl('', [Validators.required]),
  });
  constructor(private _matDialog: MatDialog,
    @Inject(MAT_DIALOG_DATA) public data: any,
    public dialogRef: MatDialogRef<GestionFonctionsCreateComponent>,
    private _adminService: AdminService,
    private _notifyService: NotifyService,
    private _adminFormGroupMapperService: AdminFormGroupMapperService) { }

  ngOnInit(): void {
    this.formControl = this.data.formGroupMapper
      ? this.data.formGroupMapper
      : this._adminFormGroupMapperService.formGroupMapperFonctions();;
  }


  onSubmit() {
    // stop here if form is invalid
    if (this.formControl.invalid) {
      return;
    }
    if (!this.data.formGroupMapper) {
      this.createFonction();
    } else {
      this.updateFonction();
    }
    this.dialogRef.close(ActionsEnum.CONFIRM);
  }

  /**  Create Event */
  createFonction() {
    this.isLoading = true;
    this._adminService.createFunction(this.formControl.value)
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

  /**  Update Event */

  updateFonction() {
    this.isLoading = true;
    this._adminService.updateFunction(this.formControl.value)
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

