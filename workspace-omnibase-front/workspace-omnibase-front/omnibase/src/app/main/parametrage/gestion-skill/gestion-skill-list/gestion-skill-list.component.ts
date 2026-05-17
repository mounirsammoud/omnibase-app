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
import { GestionSkillCreateComponent } from '../gestion-skill-create/gestion-skill-create.component';
import { ConfirmModalComponent } from 'src/app/shared/@component/confirm-modal/confirm-modal.component';
import { AdminFormGroupMapperService } from 'src/app/shared/services/admin/mapper/admin-mapper.service';

@Component({
    selector: 'app-gestion-skill-list',
    templateUrl: './gestion-skill-list.component.html',
    styleUrls: ['./gestion-skill-list.component.css'],
    standalone: false
})
export class GestionSkillListComponent implements OnInit {

  displayedColumns: string[] = ['name', "actions"];
  @ViewChild(MatPaginator) paginator = MatPaginator;
  @ViewChild(MatSort) sort = MatSort;
  dataSource: any = [];
  isLoading = false;
  isGlobalLoading = false;
  dataMapper = new DataModel();

  skillList: any = [];

  constructor(private _notifyService: NotifyService,
    private _matDialog: MatDialog,
    private _adminService: AdminService,
    private _skillformGroupMapperService: AdminFormGroupMapperService
  ) { }

  ngOnInit(): void {
    this.getListSkill();
  }

  /* Create or edtih modal */
  onCreateOrUpdate(cellValues?: any, action?: any) {

    this.dataMapper.formGroupMapper = cellValues ? this._skillformGroupMapperService.mapCellToFormGroupSkill(cellValues) : '';
    this.dataMapper.action = action ? action : ActionsEnum.CREATE;
    const dialogRef = this._matDialog.open(GestionSkillCreateComponent, {
      height: '330px',
      width: '450px',
      data: this.dataMapper,
      panelClass: 'custom-modalbox'// Utilisez la classe personnalisée ici
    });
    dialogRef.afterClosed().subscribe(result => {
      // Vérifiez la valeur de l'action sélectionnée et effectuez les actions nécessaires
      if (result == ActionsEnum.CONFIRM) {
        // refresh table
        this.getListSkill();
      }
    });


  }

  /** Edit an event */
  onEdit(cellValues: any) {
    this.onCreateOrUpdate(cellValues, ActionsEnum.UPDATE);
  }

  onCreate() {
    this.onCreateOrUpdate(ActionsEnum.CREATE);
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
        // Action de confirmation
        this.deleteSkill(cellValues?.id);
        dialogRef.close();

      } else {
        // Action annulée ou autre action
      }
    });
  }

  /**  Update Event */

  deleteSkill(skillId: number) {
    this.isLoading = true;
    this._adminService.deleteSkill(skillId)
      .subscribe({
        next: (resp) => {
          this._notifyService.openSnackBar(MessageEnum.Success, false);
          this.isLoading = false;
          this.getListSkill();
        },
        error: (resp) => {
          this.isLoading = false;
        }
      });
  }



  /** Get All list event */
  getListSkill(): void {
    this.isGlobalLoading = true;
    // build data
    this._adminService.getAllSkillType()
      .subscribe({
        next: (resp) => {
          this.skillList = resp ? resp : [];
          this.dataSource = new MatTableDataSource<Skill>(this.skillList);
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

