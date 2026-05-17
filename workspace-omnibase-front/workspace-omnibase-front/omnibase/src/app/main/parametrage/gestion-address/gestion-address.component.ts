import { Component, OnInit, ViewChild } from '@angular/core';
import { MatDialog as MatDialog } from '@angular/material/dialog';
import { MatPaginator as MatPaginator } from '@angular/material/paginator';
import { MatSort } from '@angular/material/sort';
import { MatTableDataSource as MatTableDataSource } from '@angular/material/table';
import { Skill } from 'src/app/shared/models/user/skill';
import { AdminService } from 'src/app/shared/services/admin/admin.service';
import { NotifyService } from 'src/app/shared/services/notify/notify.service';
import { ActionsEnum } from 'src/app/shared/services/utils/enum/actions-enum';
import { MessageEnum } from 'src/app/shared/services/utils/enum/message-enum';
import { DataModel } from 'src/app/shared/services/utils/modal/data-model';

@Component({
    selector: 'app-gestion-address',
    templateUrl: './gestion-address.component.html',
    styleUrls: ['./gestion-address.component.css'],
    standalone: false
})
export class GestionAddressComponent implements OnInit {


  displayedColumns: string[] = ['city', 'street', 'zipCode', "actions"];
  @ViewChild(MatPaginator) paginator = MatPaginator;
  @ViewChild(MatSort) sort = MatSort;
  dataSource: any = [];
  isLoading = false;
  isGlobalLoading = false;
  dataMapper = new DataModel();
  
  constructor(    private _notifyService: NotifyService,
    private _matDialog: MatDialog,
    private _adminService: AdminService) { }

  ngOnInit(): void {
    this.getAllAdresse();
  }

   /* Create or edtih modal */
   onCreate(cellValues?: any, action?: any) {
    /*
    this.dataMapper.formGroupMapper = cellValues ? this._eventformGroupMapperService.mapCellToFormGroup(cellValues) : '';
    this.dataMapper.action = action ? action : ActionsEnum.CREATE;
    const dialogRef = this._matDialog.open(EventsCreateViewComponent, {
      height: '530px',
      width: '650px',
      data: this.dataMapper,
      panelClass: 'custom-modalbox'// Utilisez la classe personnalisée ici
    });
    dialogRef.afterClosed().subscribe(result => {
      // Vérifiez la valeur de l'action sélectionnée et effectuez les actions nécessaires
      if (result == ActionsEnum.CONFIRM) {
        // refresh table
        this.getListEvent();
      }
    });
    */
  }

  /** Edit an event */
  onEdit(cellValues: any) {
    this.onCreate(cellValues, ActionsEnum.UPDATE);
  }

  onDeleted(cellValues: any) {
    this.onCreate(cellValues, ActionsEnum.UPDATE);
  }

   /** Get All list event */
   getAllAdresse(): void {
    this.isGlobalLoading = true;
    // build data
    this._adminService.getAllAdresse()
      .subscribe({
        next: (resp) => {
          this.dataSource = new MatTableDataSource<any>(resp ? resp : []);
          this.dataSource.paginator = this.paginator;
          this.dataSource.sort = this.sort;
          this.isGlobalLoading = false;
        },
        error: (e) => {
          this.isGlobalLoading = false;
        }
      });
    }

     // Fonction de recherche
  applyFilter(filterValue: string) {
    this.dataSource.filter = filterValue.trim().toLowerCase();
  }

}

