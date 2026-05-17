import { Component, OnInit, TemplateRef, ViewChild } from '@angular/core';
import { MatDialog as MatDialog } from '@angular/material/dialog';
import { ConsultantCreateViewsComponent } from '../consultant-create-views/consultant-create-views.component';
import { Router } from '@angular/router';
import { UserService } from 'src/app/shared/services/user/user.service';
import { User } from 'src/app/shared/models/user/user';
import { DeleteUserModalComponent } from './delete-user-modal/delete-user-modal.component';
import { FonctionEnum } from 'src/app/shared/services/utils/enum/fonction-enum';
import { MatTableDataSource as MatTableDataSource } from '@angular/material/table';
import { MatPaginator as MatPaginator } from '@angular/material/paginator';
import { MatSort } from '@angular/material/sort';

@Component({
    selector: 'app-consultants-list-view',
    templateUrl: './consultants-list-view.component.html',
    styleUrls: ['./consultants-list-view.component.css'],
    standalone: false
})
export class ConsultantsListViewComponent implements OnInit {
  users: any = [];
  isGlobalLoading = false;
  dataSource: any = [];
  clientName: any;
  displayedColumns: string[] = ['userAvatar', 'fullName', 'email', 'userSkills', 'manager', 'client', 'agency', "actions"];
  @ViewChild(MatPaginator) paginator = MatPaginator;
  @ViewChild(MatSort) sort = MatSort;

  constructor(private matDialog: MatDialog, public router: Router, public userService: UserService
  ) { }

  ngOnInit(): void {
    this.getUsers();
  }

  addUser() {
    this.router.navigate(["/consultants/create"]);
  }

  getUsers() {
    this.isGlobalLoading = true;
      const functionList = [FonctionEnum.CONSULTANT, FonctionEnum.CTO];
    // const functionList = [FonctionEnum.DIRECTEUR + "," + FonctionEnum.DIRECTEUR_AJOINT + "," + FonctionEnum.DIRECTEUR_AGENCE + "," + FonctionEnum.CHARGE_RH];
    // build data
    this.userService.getUsersByFunction(functionList)
      .subscribe({
        next: (resp: any) => {
          if (resp) {
            console.log(" getUsersByFunction ===> ",resp);
            this.dataSource = new MatTableDataSource<any>(resp ? resp : []);
            this.dataSource.paginator = this.paginator;
            this.dataSource.sort = this.sort;
            this.isGlobalLoading = false;
          }
        },
        error: (e) => {
          this.isGlobalLoading = false;
        }
      });
  }

  // Fonction pour extraire les noms et les joindre par des virgules
  extractNamesAndJoin(jsonData: any): string {
    return jsonData?.name + "";
  }


  public ifNullNotDefine(text: any) {
    if (text) {
      return text;
    }
    return "Non dédini";
  }

  public joinIfExist(text: any) {
    if (text) {
      return text;
    }
    return "Non dédini";
  }

  getPhotoUser(idUser: String, avatar: String): String {
    if (avatar) {
      console.log("this.userService.getPhoto(idUser, avatar) ===> ", this.userService.getPhoto(idUser, avatar));
      return this.userService.getPhoto(idUser, avatar)
    }
    return "assets/images/default-user.jpg"
  }

  openModalDeleteUser(user: User) {
    console.log(" user log ===> ", user);
    const dialogRef = this.matDialog.open(DeleteUserModalComponent, {
      height: '200px',
      width: '500px',
      data: user ? user : null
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

