import { Component, OnInit, ViewChild } from '@angular/core';
import { MatDialog as MatDialog } from '@angular/material/dialog';
import { MatPaginator as MatPaginator } from '@angular/material/paginator';
import { MatSort } from '@angular/material/sort';
import { MatTableDataSource as MatTableDataSource } from '@angular/material/table';
import { Router } from '@angular/router';
import { DeleteUserModalComponent } from 'src/app/main/consultants-views/consultants-list-view/delete-user-modal/delete-user-modal.component';
import { User } from 'src/app/shared/models/user/user';
import { UserService } from 'src/app/shared/services/user/user.service';

@Component({
    selector: 'app-gestion-user-permissions-list',
    templateUrl: './gestion-user-permissions-list.component.html',
    styleUrls: ['./gestion-user-permissions-list.component.css'],
    standalone: false
})
export class GestionUserPermissionsListComponent implements OnInit {

  displayedColumns: string[] = ['userAvatar','fullName', 'email', "actions"];
  @ViewChild(MatPaginator) paginator = MatPaginator;
  @ViewChild(MatSort) sort = MatSort;
  isGlobalLoading = false;
  dataSource: any = [];
  userSelected: User | any;
  loadingData = false;
  constructor(private matDialog: MatDialog, public router: Router, public _userService: UserService
  ) { }

  ngOnInit(): void {
    this.getUsers();
  }

  onEdit(element: any) {
    this.router.navigate(["/setting/user-permission-view/"+element.id]);
  }

  getUsers() {
    this._userService.getUsers()
      .subscribe({
        next: (resp: any) => {
          this.isGlobalLoading = false;
          this.dataSource = new MatTableDataSource<User>(resp ? resp : []);
          this.dataSource.paginator = this.paginator;
          this.dataSource.sort = this.sort;

        },
        error: (resp) => {
          this.isGlobalLoading = false;
        }
      });
  }

  public ifNullNotDefine(text: any) {
    if (text) {
      return text;
    }
    return "Non dédini";
  }

  getPhotoUser(idUser: String, avatar: String): String {
    if (avatar) {
      return this._userService.getPhoto(idUser, avatar)
    }
    return "assets/images/default-user.jpg"
  }

  openModalDeleteUser(user: User) {
    this.userSelected = user;
    const dialogRef = this.matDialog.open(DeleteUserModalComponent, {
      height: '200px',
      width: '500px',
      data: this.userSelected
    });
    dialogRef.afterClosed().subscribe(result => {
      this.getUsers();
    });
  }

    // Fonction de recherche
    applyFilter(filterValue: string) {
      this.dataSource.filter = filterValue.trim().toLowerCase();
    }

}

