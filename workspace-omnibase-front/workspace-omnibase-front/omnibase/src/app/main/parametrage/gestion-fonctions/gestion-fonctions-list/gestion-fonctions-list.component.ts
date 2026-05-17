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
import { GestionFonctionsCreateComponent } from '../gestion-fonctions-create/gestion-fonctions-create.component';
import { AdminFormGroupMapperService } from 'src/app/shared/services/admin/mapper/admin-mapper.service';
import { ConfirmModalComponent } from 'src/app/shared/@component/confirm-modal/confirm-modal.component';

@Component({
    selector: 'app-gestion-fonctions-list',
    templateUrl: './gestion-fonctions-list.component.html',
    styleUrls: ['./gestion-fonctions-list.component.css'],
    standalone: false
})
export class GestionFonctionsListComponent implements OnInit {

  displayedColumns: string[] = ['code', 'name', "actions"];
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
    this.getListFunction();
  }

  /* Create or edtih modal */
  onCreate(cellValues?: any, action?: any) {
    this.dataMapper.formGroupMapper = cellValues ? this._adminFormGroupMapperService.mapCellToFormGroupFonctions(cellValues) : '';
    this.dataMapper.action = action ? action : ActionsEnum.CREATE;
    const dialogRef = this._matDialog.open(GestionFonctionsCreateComponent, {
      height: '250px',
      width: '450px',
      data: this.dataMapper,
      panelClass: 'custom-modalbox'// Utilisez la classe personnalisée ici
    });
    dialogRef.afterClosed().subscribe(result => {
      // Vérifiez la valeur de l'action sélectionnée et effectuez les actions nécessaires
      if (result == ActionsEnum.CONFIRM) {
        // refresh table
        this.getListFunction();
      }
    });

  }

  /** Edit an event */
  onEdit(cellValues: any) {
    this.onCreate(cellValues, ActionsEnum.UPDATE);
  }

  /** Confirm Join Or Cancel Event modal */
  onDeleted(cellValues?: any) {
    this.dataSource.messageContent = 'Voulez-vous vraiment supprimer cette fonction ?';
    const dialogRef = this._matDialog.open(ConfirmModalComponent, {
      width: '350px',
      height: '165px',
      data: this.dataSource,
      panelClass: 'custom-modalbox'// Utilisez la classe personnalisée ici
    });

    dialogRef.afterClosed().subscribe(result => {

      if (result == ActionsEnum.CONFIRM) {
        // Action de confirmation
        this.deleteFonctions(cellValues?.id);
        dialogRef.close();

      } else {
        // Action annulée ou autre action
      }
    });
  }


  deleteFonctions(fonctionId: number) {
    this.isLoading = true;
    this._adminService.deleteFunction(fonctionId)
      .subscribe({
        next: (resp) => {
          this._notifyService.openSnackBar(MessageEnum.Success, false);
          this.isLoading = false;
          this.getListFunction();
        },
        error: (resp) => {
          this.isLoading = false;
        }
      });
  }


  /** Get All list event */
  getListFunction(): void {
    this.isGlobalLoading = true;
    // build data
    this._adminService.getAllFunction()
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

