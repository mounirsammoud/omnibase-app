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

@Component({
    selector: 'app-gestion-skill-create',
    templateUrl: './gestion-skill-create.component.html',
    styleUrls: ['./gestion-skill-create.component.css'],
    standalone: false
})
export class GestionSkillCreateComponent implements OnInit {

  registerForm!: FormGroup;
  submitted = false;
  isLoading = false;
  colorValue: string = '#1c5694';

  matcher = new MyErrorStateMatcher();
  horizontalPosition: MatSnackBarHorizontalPosition = 'right';
  verticalPosition: MatSnackBarVerticalPosition = 'top';
  formControl = new FormGroup({
    name: new FormControl('', [Validators.required]),
    color: new FormControl('', [Validators.required]),
  });


  constructor(
    public dialogRef: MatDialogRef<GestionSkillCreateComponent>,
    private _skillFormGroupMapperService: AdminFormGroupMapperService,
    private _adminService: AdminService,
    @Inject(MAT_DIALOG_DATA) public data: any,
    private _notifyService: NotifyService

  ) { }

  ngOnInit(): void {
    this.formControl = this.data?.formGroupMapper
      ? this.data.formGroupMapper
      : this._skillFormGroupMapperService.formGroupMapperSkill();
    this.colorValue = this.formControl?.value?.color ? this.formControl.value.color : '#1c5694';
  }

  onSubmit() {
    // stop here if form is invalid
    if (this.formControl.invalid) {
      return;
    }
    // Action de confirmation
    if (this.data.action == ActionsEnum.UPDATE) {
      this.updateSkill();
    } else {
      this.createSkill();
    }
  }

  /**  Create Event */
  createSkill() {
    this.isLoading = true;
    this._adminService.createSkill(this.formControl.value)
      .subscribe({
        next: () => {
          this._notifyService.openSnackBar(MessageEnum.Success, false);
          this.isLoading = false;
          this.dialogRef.close(ActionsEnum.CONFIRM);
        },
        error: (resp) => {
          this.isLoading = false;
        }
      });
  }

  /**  Update Event */

  updateSkill() {
    this.isLoading = true;
    this._adminService.updateSkill(this.formControl.value)
      .subscribe({
        next: (resp) => {
          this._notifyService.openSnackBar(MessageEnum.Success, false);
          this.isLoading = false;
          this.dialogRef.close(ActionsEnum.CONFIRM);
        },
        error: (resp) => {
          this.isLoading = false;
        }
      });
  }

}

