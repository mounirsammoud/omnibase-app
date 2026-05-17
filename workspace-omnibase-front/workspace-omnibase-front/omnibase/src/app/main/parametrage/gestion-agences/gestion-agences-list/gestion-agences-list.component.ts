import { Component, OnInit, ViewChild } from '@angular/core';
import { MatDialog as MatDialog } from '@angular/material/dialog';
import { MatPaginator as MatPaginator } from '@angular/material/paginator';
import { MatSort } from '@angular/material/sort';
import { AdminService } from 'src/app/shared/services/admin/admin.service';
import { AdminFormGroupMapperService } from 'src/app/shared/services/admin/mapper/admin-mapper.service';
import { NotifyService } from 'src/app/shared/services/notify/notify.service';
import { ActionsEnum } from 'src/app/shared/services/utils/enum/actions-enum';
import { DataModel } from 'src/app/shared/services/utils/modal/data-model';
import { GestionAgencesCreateComponent } from '../gestion-agences-create/gestion-agences-create.component';
import { ConfirmModalComponent } from 'src/app/shared/@component/confirm-modal/confirm-modal.component';
import { MessageEnum } from 'src/app/shared/services/utils/enum/message-enum';
import { MatTableDataSource as MatTableDataSource } from '@angular/material/table';
@Component({
    selector: 'app-gestion-agences-list',
    templateUrl: './gestion-agences-list.component.html',
    styleUrls: ['./gestion-agences-list.component.css'],
    standalone: false
})
export class GestionAgencesListComponent implements OnInit {


  displayedColumns: string[] = ['name', "address", "portable", "actions"];
  @ViewChild(MatPaginator) paginator = MatPaginator;
  @ViewChild(MatSort) sort = MatSort;
  dataSource: any = [];
  isLoading = false;
  isGlobalLoading = false;
  dataMapper = new DataModel();

  constructor(private _notifyService: NotifyService,
    private _matDialog: MatDialog,
    private _adminService: AdminService,
    private _adminFormGroupMapperService: AdminFormGroupMapperService) { }

  ngOnInit(): void {
    this.getListAgency();
  }

  /* Create or edtih modal */
  onCreate(cellValues?: any, action?: any) {
    this.dataMapper.formGroupMapper = cellValues ? this._adminFormGroupMapperService.mapCellToFormGroupAgency(cellValues) : '';
    this.dataMapper.action = action ? action : ActionsEnum.CREATE;
    const dialogRef = this._matDialog.open(GestionAgencesCreateComponent, {
      height: '370px',
      width: '450px',
      data: this.dataMapper,
      panelClass: 'custom-modalbox'// Utilisez la classe personnalisée ici
    });
    dialogRef.afterClosed().subscribe(result => {
      // Vérifiez la valeur de l'action sélectionnée et effectuez les actions nécessaires
      if (result == ActionsEnum.CONFIRM) {
        // refresh table
        this.getListAgency();
      }
    });

  }

  /** Edit an event */
  onEdit(cellValues: any) {
    this.onCreate(cellValues, ActionsEnum.UPDATE);
  }

  /** Confirm Join Or Cancel Event modal */
  onDeleted(cellValues?: any) {
    this.dataSource.messageContent = 'Voulez-vous vraiment supprimer cette agences ?';
    const dialogRef = this._matDialog.open(ConfirmModalComponent, {
      width: '350px',
      height: '165px',
      data: this.dataSource,
      panelClass: 'custom-modalbox'// Utilisez la classe personnalisée ici
    });

    dialogRef.afterClosed().subscribe(result => {

      if (result == ActionsEnum.CONFIRM) {
        // Action de confirmation
        this.deleteAgency(cellValues?.id);
        dialogRef.close();

      } else {
        // Action annulée ou autre action
      }
    });
  }


  deleteAgency(agencyId: number) {
    this.isLoading = true;
    this._adminService.deleteAgency(agencyId)
      .subscribe({
        next: (resp) => {
          this._notifyService.openSnackBar(MessageEnum.Success, false);
          this.isLoading = false;
          this.getListAgency();
        },
        error: (resp) => {
          this.isLoading = false;
        }
      });
  }


  /** Get All list event */
  getListAgency(): void {
    this.isGlobalLoading = true;
    // build data
    this._adminService.getAllAgency()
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

    // Agency de recherche
    applyFilter(filterValue: string) {
      this.dataSource.filter = filterValue.trim().toLowerCase();
    }


}

