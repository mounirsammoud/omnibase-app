import { Component, Inject, OnInit } from '@angular/core';
import { FormGroup } from '@angular/forms';
import { MAT_DIALOG_DATA as MAT_DIALOG_DATA, MatDialog as MatDialog, MatDialogRef as MatDialogRef } from '@angular/material/dialog';
import { MatSnackBarHorizontalPosition as MatSnackBarHorizontalPosition, MatSnackBarVerticalPosition as MatSnackBarVerticalPosition } from '@angular/material/snack-bar';
import { ConfirmModalComponent } from 'src/app/shared/@component/confirm-modal/confirm-modal.component';
import { AdminService } from 'src/app/shared/services/admin/admin.service';
import { AdminFormGroupMapperService } from 'src/app/shared/services/admin/mapper/admin-mapper.service';
import { NotifyService } from 'src/app/shared/services/notify/notify.service';
import { UserService } from 'src/app/shared/services/user/user.service';
import { ActionsEnum } from 'src/app/shared/services/utils/enum/actions-enum';
import { MessageEnum } from 'src/app/shared/services/utils/enum/message-enum';
import { MyErrorStateMatcher } from 'src/app/shared/services/utils/error-matcher/my-error-state-matcher';

@Component({
    selector: 'app-gestion-permissions-create',
    templateUrl: './gestion-permissions-create.component.html',
    styleUrls: ['./gestion-permissions-create.component.css'],
    standalone: false
})
export class GestionPermissionsCreateComponent implements OnInit {

  
  registerForm!: FormGroup;
  submitted = false;
  isLoading = false;

  matcher = new MyErrorStateMatcher();
  horizontalPosition: MatSnackBarHorizontalPosition = 'right';
  verticalPosition: MatSnackBarVerticalPosition = 'top';
  formControl: any;

  constructor(
    private _matDialog: MatDialog,
    @Inject(MAT_DIALOG_DATA) public data: any,
    private _permissionFormGroupMapperService: AdminFormGroupMapperService,
    public dialogRef: MatDialogRef<GestionPermissionsCreateComponent>,
    private _adminService: AdminService,
    private _notifyService: NotifyService,
    private _userService: UserService
  ) { }

  ngOnInit(): void {
    this.formControl = this.data.formGroupMapper
      ? this.data.formGroupMapper
      : this._permissionFormGroupMapperService.formGroupMapperPermission();
  }

  onSubmit() {
    // stop here if form is invalid
    if (this.formControl.invalid) {
      return;
    }
    this.openConfirmDialogComponent();
  }

  /** Confirm Dialog  */
  openConfirmDialogComponent() {
    const _dialogConfirmRef = this._matDialog.open(ConfirmModalComponent, {
      width: '350px',
      height: '245px'
    });

    _dialogConfirmRef.afterClosed().subscribe(result => {
      // Vérifiez la valeur de l'action sélectionnée et effectuez les actions nécessaires
      if (result === ActionsEnum.CONFIRM) {
        // Action de confirmation
        if (this.data.action == ActionsEnum.UPDATE) {
          this.updatePermissions();
        } else {
          this.createPermissions();
        }
        this.dialogRef.close(ActionsEnum.CONFIRM);
      } else {
        // Action annulée ou autre action
      }
    });
  }

  /**  Create Permissions */
  createPermissions() {
    this.isLoading = true;
    this._userService.createPermissions(this.formControl.value)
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

  /**  Update Permissions */

  updatePermissions() {
    this.isLoading = true;
    this._userService.updatePermissions(this.formControl.value)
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

