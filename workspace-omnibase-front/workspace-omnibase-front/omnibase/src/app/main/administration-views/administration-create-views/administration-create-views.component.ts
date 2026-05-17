import {Component, Inject, OnInit} from '@angular/core';
import {FormControl, FormGroup, Validators} from '@angular/forms';
import {MAT_DIALOG_DATA as MAT_DIALOG_DATA, MatDialogRef as MatDialogRef} from '@angular/material/dialog';
import {Employe} from 'src/app/shared/models/employe/employe';
import {EmployeService} from 'src/app/shared/services/employees/employe.service';
import {NotifyService} from 'src/app/shared/services/notify/notify.service';
import {UserService} from 'src/app/shared/services/user/user.service';
import {MessageEnum} from 'src/app/shared/services/utils/enum/message-enum';
import {MyErrorStateMatcher} from 'src/app/shared/services/utils/error-matcher/my-error-state-matcher';
import {FonctionEnum} from "../../../shared/services/utils/enum/fonction-enum";
import {FunctionService} from "../../../shared/services/user/function.service";


@Component({
    selector: 'app-administration-create-views',
    templateUrl: './administration-create-views.component.html',
    styleUrls: ['./administration-create-views.component.css'],
    standalone: false
})
export class AdministrationCreateViewsComponent implements OnInit {


  isLoading = false;
  matcher = new MyErrorStateMatcher();
  employe: any = [];
  isEdit = false;
  functions: any = [];
  functionSelected: any;
  newEmploye: Employe | any

  formControl = new FormGroup({
    nom: new FormControl('', [Validators.required]),
    prenoms: new FormControl('', [Validators.required]),
    functionId: new FormControl('', [Validators.required]),
    email: new FormControl('', ),
    photo: new FormControl(null, null),
  });


  nomFichier = 'Choisir votre fichier';
  imageData: any;
  fichier: any;
  photo: any;
  filesData: any = [];
  file: any;

  constructor(public dialogRef: MatDialogRef<AdministrationCreateViewsComponent>,
    private employeService: EmployeService,
    private userService : UserService,
    private functionService: FunctionService,
    @Inject(MAT_DIALOG_DATA) public data: any,
    private _notifyService: NotifyService) { }

  ngOnInit(): void {
    this.getFunctionsByCode();
    if (this.data) {
      this.mapEmployeEdit(this.data);
      this.isEdit = true;
      this.employeService.getById(this.data.id).subscribe(result => {
        this.employe = result;
        this.mapEmployeEdit(this.employe);
        this.getPhotoEmploye();
      })
    }
  }



  onSubmit() {
    if (this.formControl.invalid) {
      return;
    }
    this.buildEmploye(this.employe);
    if (this.isEdit) {
      this.editEmploye(this.employe);
    } else {
      this.saveEmploye(this.employe);
    }
  }

  private buildEmploye(employe: Employe) {
    employe.nom = this.formControl.controls.nom.value;
    employe.prenoms = this.formControl.controls.prenoms.value;
    employe.functionId = this.formControl.controls.functionId.value;
    employe.email = this.formControl.controls.email.value;
    employe.id = this.isEdit ? this.data.id : null;
  }

  private mapEmployeEdit(employe: Employe) {
    this.formControl.controls.nom.setValue(employe.nom);
    this.formControl.controls.prenoms.setValue(employe.prenoms);
    this.formControl.controls.functionId.setValue(employe?.function?.id);
    this.formControl.controls.email.setValue(employe.email);
  }

  private saveEmploye(employe: Employe) {
    if (this.fichier) {
      this.setPhoto(employe);
    }
    this.isLoading = true;
    this.employeService.createEmploye(employe).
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


  private editEmploye(employe: Employe) {
    employe.id = this.employe.id;
    this.setFileInfo(employe);
    this.employeService.updateEmploye(employe).subscribe({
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

   private setPhoto(employe: Employe) {
    employe.photo = new Object();
    employe.photo.fileBase64 = this.fichier.fileBase64;
    employe.photo.fileName = this.fichier.fileName;
    employe.photo.extension = this.fichier.extension;
   }

  private setFileInfo(employe: Employe) {
    if (this.fichier) {
      this.setPhoto(employe);
    }
  }

  processFilePhoto(event: any, doc?: any) {
    const reader = new FileReader();
    const file = event.target.files[0];
    this.file = file;
    reader.onload = (readerEvent) => {
      const data = (readerEvent.target as any).result;
      this.imageData = data;
      const fileDatas = file.name.split('.');
      this.fichier = {
        fileName: fileDatas[0] ? fileDatas[0].replace(/ /g, '_') : '',
        extension: fileDatas[fileDatas.length - 1],
        fileBase64: data.split(',')[1],
      };
      if (this.fichier) {
        this.filesData.push(this.fichier);
      }
      event.stopPropagation();
    };
    reader.readAsDataURL(event.target.files[0]);
    event.preventDefault();
  }

  getPhotoEmploye() {
    if (this.isEdit && this.employe.image) {
      this.imageData = this.userService.getPhoto(this.employe.id, this.employe.image);
      console.log("image data : " + this.imageData)
    } else {
      this.imageData = "assets/images/default-user.jpg"
    }
  }


  getFunctionsByCode() {
    const functions = [FonctionEnum.COMMERCIAL, FonctionEnum.AGENCY_DIRECTOR, FonctionEnum.CTO
      , FonctionEnum.DIRECTOR, FonctionEnum.HR_DIRECTOR, FonctionEnum.ASSISTANT_DIRECTOR, FonctionEnum.RECRUITMENT_OFFICER];
    this.functionService.getFunctionsByCodes(functions)
      .subscribe({
        next: (resp) => {
          this.functions = resp ? resp : [];
        },
        error: (resp) => {
        }
      });
  }


}


