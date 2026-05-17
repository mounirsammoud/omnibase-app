import { CdkDragDrop, moveItemInArray, transferArrayItem } from '@angular/cdk/drag-drop';
import { Component, EventEmitter, Inject, OnInit, Output } from '@angular/core';
import { MAT_DIALOG_DATA as MAT_DIALOG_DATA, MatDialog as MatDialog, MatDialogRef as MatDialogRef } from '@angular/material/dialog';
import { ActivatedRoute, Router } from '@angular/router';
import { ConfirmModalComponent } from 'src/app/shared/@component/confirm-modal/confirm-modal.component';
import { User } from 'src/app/shared/models/user/user';
import { NotifyService } from 'src/app/shared/services/notify/notify.service';
import { UserService } from 'src/app/shared/services/user/user.service';
import { ActionsEnum } from 'src/app/shared/services/utils/enum/actions-enum';
import { MessageEnum } from 'src/app/shared/services/utils/enum/message-enum';
import { __values } from 'tslib';

@Component({
    selector: 'app-gestion-user-permissions-view',
    templateUrl: './gestion-user-permissions-view.component.html',
    styleUrls: ['./gestion-user-permissions-view.component.css'],
    standalone: false
})
export class GestionUserPermissionsViewComponent implements OnInit {

  userId: any;
  userSelected: any;
  photo: any;
  clients: any = [];
  newUser: User | any;
  isLoading = false;
  loadingData = false;
  globalPermissionList: any = [];
  currentPermissionList: any = [];
  permissionWhoseUserHasNotList: any = [];
  
  modalDatas: any = [];
  constructor(
    private _matDialog: MatDialog,
    @Inject(MAT_DIALOG_DATA) public data: any,
    private dialogRef: MatDialogRef<GestionUserPermissionsViewComponent>,
    private activatedRoute: ActivatedRoute, private userService: UserService,
    private router: Router,
    private _notifyService: NotifyService,
    public _userService: UserService
  ) {

  }

  ngOnInit(): void {
    this.userId = this.activatedRoute.snapshot.paramMap.get('id');
    console.log(" his.userId :::> ",this.userId);
    if (this.userId) {
      this.getUserById(this.userId);
      this.loadingData = true;
    //  this.getAllPermissionByUserId(this.userId);
      this.getListAllPermissionWhoseUserHasNot(this.userId);
    } 


  }

  public getUserById(idUser: any) {
    this.userService.getById(idUser)
      .subscribe({
        next: (resp: any) => {
          this.userSelected = resp;
          this.photo = this.getPhotoUser(this.userSelected.id, this.userSelected.avatar);
          this.currentPermissionList = resp?.permissions ? resp?.permissions : [];
//          this.globalPermissionList = resp?.newPerm ? resp?.newPerm : [];
          this.checkCurrentListAndRefresh(this.currentPermissionList);

        },
        error: (e) => {
          this.isLoading = false;
        }
      });
  }


  public editUserPermissions(user: User) {
    this.userService.updateUser(user)
      .subscribe({
        next: (resp) => {
          this.isLoading = false;
          this.currentPermissionList = resp?.permissions ? resp?.permissions : [];
  //        this.globalPermissionList = resp?.newPerm ? resp?.newPerm : [];
          this.checkCurrentListAndRefresh(this.currentPermissionList);
//          this.getUserById(user.id);
          this.getListAllPermissionWhoseUserHasNot(user.id);
          this._notifyService.openSnackBar(MessageEnum.Success, false);
        },
        error: (e) => {
          this.isLoading = false;
        }
      });
  }

  checkCurrentListAndRefresh(currentPermissionList: any) {
    if(currentPermissionList.length==0){
      this.getListAllPermission();
    }
  }

  prev() {
    this.router.navigate(["/admin/gestion-permissions"]);
  }

  onRatingChanged(rating: number) {
    // this.rating = rating;
  }

  getPhotoUser(idUser: String, avatar: String): String {
    if (avatar) {
      return this.userService.getPhoto(idUser, avatar)
    }
    return "assets/images/default-user.jpg"
  }



  drop(event: CdkDragDrop<string[]>) {
    if (event.previousContainer === event.container) {
      moveItemInArray(event.container.data, event.previousIndex, event.currentIndex);
    } else {
      transferArrayItem(
        event.previousContainer.data,
        event.container.data,
        event.previousIndex,
        event.currentIndex,
      );
    }
  }

  /** Get All getListAllPermission */
  getListAllPermission(): void {
    this.isLoading = true;
    // build data
    this.userService.getAllPermission()
      .subscribe({
        next: (resp) => {
          this.globalPermissionList = resp ? resp : [];
          this.isLoading = false;
        },
        error: (e) => {
          this.isLoading = false;
        }
      });

  }


  /** Get All getListAllPermission */
  getListAllPermissionWhoseUserHasNot(userId: number): void {
    this.isLoading = true;
    // build data
    this.userService.getAllPermissionWhoseUserHasNot(userId)
      .subscribe({
        next: (resp) => {
          this.globalPermissionList = resp ? resp : [];
          this.isLoading = false;
        },
        error: (e) => {
          this.isLoading = false;
        }
      });

    
  }

  /** Get All getListAllPermission *
  getAllPermissionByUserId(userId: number): void {
    this.isLoading = true;
    // build data
    this.userService.getAllPermissionByUserId(userId)
      .subscribe({
        next: (resp) => {
          this.currentPermissionList = resp ? resp : [];
          this.isLoading = false;
        },
        error: (e) => {
          this.isLoading = false;
        }
      });
  }
  */



  /** Confirm Dialog  */
  addUserPermissions(user: User) {
    this.modalDatas.messageContent = 'Voulez-vous vraiment ajouter ces permissions ?';
    const _dialogConfirmRef = this._matDialog.open(ConfirmModalComponent, {
      width: '400px',
      height: '165px',
      panelClass: 'custom-modalbox',
      data: this.modalDatas
    });

    _dialogConfirmRef.afterClosed().subscribe(result => {
      // Vérifiez la valeur de l'action sélectionnée et effectuez les actions nécessaires
      if (result === ActionsEnum.CONFIRM) {
        // Action de confirmation
        user.permissions = this.currentPermissionList;
        this.editUserPermissions(user);
        //     this.dialogRef.close(ActionsEnum.CONFIRM);
      } else {
        // Action annulée ou autre action
      }
    });
  }



  findDistinctObjects() {
    this.permissionWhoseUserHasNotList = this.globalPermissionList.filter((globalP: any) =>
      !this.currentPermissionList.some((currentP: any) => this.areEqual(globalP, currentP))
    );
  }

  areEqual(object1: any, object2: any): boolean {
    // Compare object properties here to determine if they are equal.
    return object1.id === object2.id; // For example, compare the ID.
  }

}

