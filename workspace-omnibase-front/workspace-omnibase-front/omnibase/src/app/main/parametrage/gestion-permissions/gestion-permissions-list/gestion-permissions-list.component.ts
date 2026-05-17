import { Component, OnInit, ViewChild } from '@angular/core';
import { MatDialog as MatDialog } from '@angular/material/dialog';
import { MatPaginator as MatPaginator } from '@angular/material/paginator';
import { MatSort } from '@angular/material/sort';
import { AdminService } from 'src/app/shared/services/admin/admin.service';
import { NotifyService } from 'src/app/shared/services/notify/notify.service';
import { ActionsEnum } from 'src/app/shared/services/utils/enum/actions-enum';
import { DataModel } from 'src/app/shared/services/utils/modal/data-model';
import { GestionPermissionsCreateComponent } from '../gestion-permissions-create/gestion-permissions-create.component';
import { ConfirmModalComponent } from 'src/app/shared/@component/confirm-modal/confirm-modal.component';
import { MessageEnum } from 'src/app/shared/services/utils/enum/message-enum';
import { MatTableDataSource as MatTableDataSource } from '@angular/material/table';
import { UserService } from 'src/app/shared/services/user/user.service';
import { AdminFormGroupMapperService } from 'src/app/shared/services/admin/mapper/admin-mapper.service';

@Component({
    selector: 'app-gestion-permissions-list',
    templateUrl: './gestion-permissions-list.component.html',
    styleUrls: ['./gestion-permissions-list.component.css'],
    standalone: false
})
export class GestionPermissionsListComponent implements OnInit {

  displayedColumns: string[] = ['name', "actions"];
  @ViewChild(MatPaginator) paginator = MatPaginator;
  @ViewChild(MatSort) sort = MatSort;
  dataSource: any = [];
  isLoading = false;
  isGlobalLoading = false;
  dataMapper = new DataModel();
  constructor(private _notifyService: NotifyService,
    private _matDialog: MatDialog,
    private _adminService: AdminService,
    private _permissionsformGroupMapperService: AdminFormGroupMapperService,
    private __userService: UserService
  ) { }

  ngOnInit(): void {
    this.getListPermission();
  }

  /* Create or edtih modal */
  onCreate(cellValues?: any, action?: any) {

    this.dataMapper.formGroupMapper = cellValues ? this._permissionsformGroupMapperService.mapCellToFormGroupPermission(cellValues) : '';
    this.dataMapper.action = action ? action : ActionsEnum.CREATE;
    const dialogRef = this._matDialog.open(GestionPermissionsCreateComponent, {
      height: '230px',
      width: '400px',
      data: this.dataMapper,
      panelClass: 'custom-modalbox'// Utilisez la classe personnalisée ici
    });
    dialogRef.afterClosed().subscribe(result => {
      // Vérifiez la valeur de l'action sélectionnée et effectuez les actions nécessaires
      if (result == ActionsEnum.CONFIRM) {
        // refresh table
        this.getListPermission();
      }
    });


  }

  /** Edit an event */
  onEdit(cellValues: any) {
    this.onCreate(cellValues, ActionsEnum.UPDATE);
  }

  /** Confirm Join Or Cancel Event modal */
  onDeleted(cellValues?: any) {
    const dialogRef = this._matDialog.open(ConfirmModalComponent, {
      width: '350px',
      height: '215px',
      data: cellValues,
      panelClass: 'custom-modalbox'// Utilisez la classe personnalisée ici
    });

    dialogRef.afterClosed().subscribe(result => {

      if (result == ActionsEnum.CONFIRM) {
        this.deletePermission(cellValues?.id);
        dialogRef.close();

      } else {
        // Action annulée ou autre action
      }
    });
  }

  /**  Update Event */

  deletePermission(permissionId: number) {
    this.isLoading = true;
    this.__userService.deletePermissions(permissionId)
      .subscribe({
        next: (resp) => {
          this._notifyService.openSnackBar(MessageEnum.Success, false);
          this.isLoading = false;
          this.getListPermission();
        },
        error: (resp) => {
          this.isLoading = false;
        }
      });
  }



  /** Get All list event */
  getListPermission(): void {
    this.isGlobalLoading = true;
    // build data
    this.__userService.getAllPermission()
      .subscribe({
        next: (resp) => {
          this.dataSource = new MatTableDataSource<Permissions>(resp ? resp : []);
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

