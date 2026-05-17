import { Component, Inject, OnInit, ViewEncapsulation } from '@angular/core';
import { MAT_DIALOG_DATA as MAT_DIALOG_DATA, MatDialog as MatDialog, MatDialogRef as MatDialogRef } from '@angular/material/dialog';
import { UtilsService } from 'src/app/shared/services/utils/services/utils.service';
import { ActionsEnum } from '../../services/utils/enum/actions-enum';

@Component({
    selector: 'app-confirm-modal',
    templateUrl: './confirm-modal.component.html',
    styleUrls: ['./confirm-modal.component.css'],
    standalone: false
})
export class ConfirmModalComponent implements OnInit {
  messageContent : string = "Voulez-vous vraiment effectuer cette action ?";
  constructor(public dialog: MatDialog,
    public dialogRef: MatDialogRef<ConfirmModalComponent>,
    @Inject(MAT_DIALOG_DATA) public data: any,
    public _utilsService: UtilsService
  ) { }

  ngOnInit(): void {
    this.messageContent = this.data && this.data.messageContent ? this.data.messageContent : this.messageContent;
  }


  onNoClick(): void {
    this.dialogRef.close(ActionsEnum.CANCEL);
  }

  onYesClick(): void {
    this.dialogRef.close(ActionsEnum.CONFIRM);
  }


}

