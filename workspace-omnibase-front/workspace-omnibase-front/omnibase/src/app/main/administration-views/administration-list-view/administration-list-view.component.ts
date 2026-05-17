import { Component, OnInit, ViewChild } from '@angular/core';
import { MatDialog as MatDialog } from '@angular/material/dialog';;
import { MatPaginator as MatPaginator } from '@angular/material/paginator';
import { MatSort } from '@angular/material/sort';
import { AdministrationCreateViewsComponent } from '../administration-create-views/administration-create-views.component';
import { MatTableDataSource as MatTableDataSource } from '@angular/material/table'
import { Router } from '@angular/router';
import { EmployeService } from 'src/app/shared/services/employees/employe.service';
import { Employe } from 'src/app/shared/models/employe/employe';
import { AdministrationDeleteViewComponent } from '../administration-delete-view/administration-delete-view.component';
import { UserService } from 'src/app/shared/services/user/user.service';
import { FonctionEnum } from 'src/app/shared/services/utils/enum/fonction-enum';

@Component({
    selector: 'app-administration-list-view',
    templateUrl: './administration-list-view.component.html',
    styleUrls: ['./administration-list-view.component.css'],
    standalone: false
})
export class AdministrationListViewComponent implements OnInit {

  displayedColumns: string[] = ['photo','nom', 'prenoms', 'function','email', "actions"];
  @ViewChild(MatPaginator) paginator = MatPaginator;
  @ViewChild(MatSort, { static: true }) sort = MatSort;
  isGlobalLoading = false;
  dataSource: any = [];
  userDatas: Employe | any;
  loadingData = false;

  constructor(private matDialog: MatDialog, public router: Router, 
    public employeService: EmployeService,
    public _userService: UserService
    ) { }

  ngOnInit(): void {
    this.getEmployes();
  }

  addEmploye() {
    this.openModalEmploye();
  }

   getEmployes() {

    const code =[FonctionEnum.CONSULTANT];

    this.employeService.getFunctionWithoutConsultants(code)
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

  onEdit(element: any) {
    this.openModalEmploye(element);
  }
  onDeleted(element: any) {
    this.openModalDeleteRmploye(element);
  }

  openModalEmploye(employe?: Employe) {
    this.userDatas = employe;
    const dialogRef = this.matDialog.open(AdministrationCreateViewsComponent, {
      height: '500px',
      width: '850px',
      data: this.userDatas,
      panelClass: 'custom-modalbox'// Utilisez la classe personnalisée ici
    });
    dialogRef.afterClosed().subscribe(result => {
      this.getEmployes();
    });
  }

  openModalDeleteRmploye(employe: Employe) {
    const dialogRef = this.matDialog.open(AdministrationDeleteViewComponent, {
      height: '200px',
      width: '500px',
      data: employe
    });
    dialogRef.afterClosed().subscribe(result => {
      this.getEmployes();
    });
  }

  applyFilter(filterValue: string) {
    this.dataSource.filter = filterValue.trim().toLowerCase();
  }

  getPhotoUser(idUser: String, avatar: String): String {
    if (avatar) {
      return this._userService.getPhoto(idUser, avatar)
    }
    return "assets/images/default-user.jpg"
  }

}


