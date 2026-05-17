import { Component, OnInit, ViewChild } from '@angular/core';
import { MatDialog as MatDialog } from '@angular/material/dialog';
import { MatPaginator as MatPaginator } from '@angular/material/paginator';
import { MatSort } from '@angular/material/sort';
import { MatTableDataSource as MatTableDataSource } from '@angular/material/table';
import { Router } from '@angular/router';
import { DeleteUserModalComponent } from 'src/app/main/consultants-views/consultants-list-view/delete-user-modal/delete-user-modal.component';
import { User } from 'src/app/shared/models/user/user';
import { UserService } from 'src/app/shared/services/user/user.service';
import { GestionUserCreateComponent } from '../gestion-user-create/gestion-user-create.component';
import { Subject } from 'rxjs';

@Component({
    selector: 'app-gestion-user-list',
    templateUrl: './gestion-user-list.component.html',
    styleUrls: ['./gestion-user-list.component.css'],
    standalone: false
})
export class GestionUserListComponent implements OnInit {


  filterValues = {
    fullName: '',
    email: ''
  };


  displayedColumns: string[] = ['userAvatar','fullName', 'email', "actions"];
  @ViewChild(MatPaginator) paginator = MatPaginator;
  @ViewChild(MatSort, { static: true }) sort = MatSort;
  isGlobalLoading = false;
  //  users: any = [];
  dataSource: any = [];
  userDatas: User | any;
  loadingData = false;
  // For last name query
  public searchTerm$ = new Subject<string>();

  constructor(private matDialog: MatDialog, public router: Router, public _userService: UserService
  ) {
    this.dataSource.filterPredicate = (data: any, filter: string) => {
      return data.fullName.toLocaleLowerCase().includes(filter);
    }

  }

  ngOnInit(): void {
    this.getUsers();;
  }

  onEdit(element: any) {
    this.openModalUser(element);
  }
  onDeleted(element: any) {
    this.openModalDeleteUser(element);
  }

  addUser() {
    this.openModalUser();
  }

  getUsers() {
    this._userService.getUsers()
      .subscribe({
        next: (resp: any) => {
          this.isGlobalLoading = false;
          this.dataSource = new MatTableDataSource<any>(resp ? resp : []);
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

  openModalUser(user?: User) {
    this.userDatas = user;
    const dialogRef = this.matDialog.open(GestionUserCreateComponent, {
      height: '500px',
      width: '850px',
      data: this.userDatas,
      panelClass: 'custom-modalbox'// Utilisez la classe personnalisée ici
    });
    dialogRef.afterClosed().subscribe(result => {
      this.getUsers();
    });
  }

  openModalDeleteUser(user: User) {
    const dialogRef = this.matDialog.open(DeleteUserModalComponent, {
      height: '200px',
      width: '500px',
      data: user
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

