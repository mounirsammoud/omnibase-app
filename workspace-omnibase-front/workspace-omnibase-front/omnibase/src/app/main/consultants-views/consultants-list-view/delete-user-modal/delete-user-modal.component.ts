import { Component, OnInit, Inject } from '@angular/core';
import { MAT_DIALOG_DATA as MAT_DIALOG_DATA, MatDialog as MatDialog, MatDialogRef as MatDialogRef } from '@angular/material/dialog';
import { UserService } from 'src/app/shared/services/user/user.service';

@Component({
    selector: 'app-delete-user-modal',
    templateUrl: './delete-user-modal.component.html',
    styleUrls: ['./delete-user-modal.component.css'],
    standalone: false
})
export class DeleteUserModalComponent implements OnInit {
  loadingData = false;
  constructor(public dialog: MatDialog,
    public dialogRef: MatDialogRef<DeleteUserModalComponent>,
    @Inject(MAT_DIALOG_DATA) public data: any, private userService: UserService) {
     }

  ngOnInit(): void {
  }

  deleteUser(){
    this.loadingData = true;
    this.userService.deleteUser(this.data.id).subscribe(result =>{
      if(result){
        this.loadingData = false;
        this.dialogRef.close();        
      }
    })
  }
}

