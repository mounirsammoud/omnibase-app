import { Component, Inject, OnInit } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';
import { MAT_DIALOG_DATA as MAT_DIALOG_DATA, MatDialogRef as MatDialogRef } from '@angular/material/dialog';
import { User } from 'src/app/shared/models/user/user';
import { NotifyService } from 'src/app/shared/services/notify/notify.service';
import { UserService } from 'src/app/shared/services/user/user.service';
import { MessageEnum } from 'src/app/shared/services/utils/enum/message-enum';
import { MyErrorStateMatcher } from 'src/app/shared/services/utils/error-matcher/my-error-state-matcher';

@Component({
    selector: 'app-gestion-user-create',
    templateUrl: './gestion-user-create.component.html',
    styleUrls: ['./gestion-user-create.component.css'],
    standalone: false
})
export class GestionUserCreateComponent implements OnInit {
  isLoading = false;
  matcher = new MyErrorStateMatcher();
  user: any = [];
  isEdit = false;
  formControl = new FormGroup({
    firstName: new FormControl('', [Validators.required]),
    lastName: new FormControl('', [Validators.required]),
    email: new FormControl('', [
      Validators.pattern('^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-z]+$'),
      Validators.required,
    ]),
    password: new FormControl('', ),
    gender: new FormControl('', [Validators.required]),
    consultantPhoto: new FormControl(null, null),
  });
  hidePassword: boolean = true
  nomFichier = 'Choisir votre fichier';
  imageData: any;
  fileAvatar: any;
  filesData: any = [];
  file: any;
  constructor(public dialogRef: MatDialogRef<GestionUserCreateComponent>,
    private userService: UserService,
    @Inject(MAT_DIALOG_DATA) public data: any,
    private _notifyService: NotifyService) { }

  ngOnInit(): void {
    if (this.data) {
      this.mapUserEdit(this.data);
      this.isEdit = true;
      this.userService.getById(this.data.id).subscribe(result => {
        this.user = result;
        this.mapUserEdit(this.user);
        this.getPhotoUser();
      })
    }
  }


  onSubmit() {
    if (this.formControl.invalid) {
      return;
    }
    this.buildUser(this.user);
    if (this.isEdit) {
      this.editUser(this.user);
    } else {
      this.saveUser(this.user);
    }
  }

  private buildUser(user: User) {
    user.firstName = this.formControl.controls.firstName.value;
    user.lastName = this.formControl.controls.lastName.value;
    user.email = this.formControl.controls.email.value;
    user.password = this.formControl.controls.password.value;
    user.gender = this.formControl.controls.gender.value;
    user.id = this.isEdit ? this.data.id : null;
  }

  private mapUserEdit(user: User) {
    this.formControl.controls.firstName.setValue(user.firstName);
    this.formControl.controls.lastName.setValue(user.lastName);
    this.formControl.controls.email.setValue(user.email);
    this.formControl.controls.password.setValue(user.password)
    this.formControl.controls.gender.setValue(user.gender)
  }

  private saveUser(user: User) {
    if (this.fileAvatar) {
      this.setFileAvatar(user);
    }
    this.isLoading = true;
    this.userService.createUser(user).
      subscribe({
        next: (resp) => {
          this.isLoading = false;
          this._notifyService.openSnackBar(MessageEnum.Success, false);
          this.dialogRef.close();
        },
        error: (resp) => {
          this.isLoading = false;
        }
      });
  }


  private editUser(user: User) {
    user.id = this.user.id;
    this.setFileInfo(user);
    this.userService.updateUser(user).subscribe({
      next: (resp) => {
        this.isLoading = false;
        this._notifyService.openSnackBar(MessageEnum.Success, false);
        this.dialogRef.close();
      },
      error: (resp) => {
        this.isLoading = false;
      }
    });
  }

  private setFileAvatar(user: User) {
    user.userAvatar = new Object();
    user.userAvatar.fileBase64 = this.fileAvatar.fileBase64;
    user.userAvatar.fileName = this.fileAvatar.fileName;
    user.userAvatar.extension = this.fileAvatar.extension;
  }

  private setFileInfo(user: User) {
    if (!this.fileAvatar) {
      user.avatar = this.user.avatar;
    } else {
      this.setFileAvatar(user);
    }
  }

  processFilePhoto(event: any, doc?: any) {
    const reader = new FileReader();
    const file = event.target.files[0];
    this.file = file;
    reader.onload = (readerEvent) => {
      const data = (readerEvent.target as any).result;
      this.imageData = data.split('.')[0];
      const fileDatas = file.name.split('.');
      this.fileAvatar = {
        fileName: fileDatas[0] ? fileDatas[0].replace(/ /g, '_') : '',
        extension: fileDatas[fileDatas.length - 1],
        fileBase64: data.split(',')[1],
      };
      if (this.fileAvatar) {
        this.filesData.push(this.fileAvatar);
      }
      event.stopPropagation();
    };
    reader.readAsDataURL(event.target.files[0]);
    event.preventDefault();
  }

  getPhotoUser() {
    if (this.isEdit && this.user.avatar) {
      this.imageData = this.userService.getPhoto(this.user.id, this.user.avatar);
    } else {
      this.imageData = "assets/images/default-user.jpg"
    }
  }

  togglePasswordVisibility() {
    this.hidePassword = !this.hidePassword;
  }


}

