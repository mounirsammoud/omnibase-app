import { Component, OnInit, Inject } from '@angular/core';
import { MAT_DIALOG_DATA as MAT_DIALOG_DATA, MatDialog as MatDialog, MatDialogRef as MatDialogRef } from '@angular/material/dialog';
import { EmployeService } from 'src/app/shared/services/employees/employe.service';
import { NotifyService } from 'src/app/shared/services/notify/notify.service';
import { MessageEnum } from 'src/app/shared/services/utils/enum/message-enum';

@Component({
    selector: 'app-administration-delete-view',
    templateUrl: './administration-delete-view.component.html',
    styleUrls: ['./administration-delete-view.component.css'],
    standalone: false
})
export class AdministrationDeleteViewComponent implements OnInit {

  loadingData = false;
  constructor(public dialog: MatDialog,
    public dialogRef: MatDialogRef<AdministrationDeleteViewComponent>,
    @Inject(MAT_DIALOG_DATA) public data: any, private employeService: EmployeService,
    private _notifyService: NotifyService) {
     }

  ngOnInit(): void {
  }

  deleteEmploye(){
    this.loadingData = true;
    this.employeService.deleteEmploye(this.data.id).subscribe({
      next: (resp) => {
        this.loadingData = false;
        this._notifyService.openSnackBar(MessageEnum.Success, false);
        this.dialogRef.close();
      },
      error: (resp) => {
        this.loadingData = false;
      }
    })
  }


}


