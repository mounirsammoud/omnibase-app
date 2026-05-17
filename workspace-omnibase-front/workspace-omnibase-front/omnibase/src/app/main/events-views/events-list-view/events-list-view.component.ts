import { AfterViewInit, Component, OnInit, ViewChild } from '@angular/core';
import { EventsCreateViewComponent } from '../events-create-view/events-create-view.component';
import { MatDialog as MatDialog } from '@angular/material/dialog';
import { EventDto } from 'src/app/shared/models/event/event-dto';
import { MatPaginator as MatPaginator } from '@angular/material/paginator';
import { EventApiService } from '../../../shared/services/event/event-api.service';
import { MatSort } from '@angular/material/sort';
import { MatTableDataSource as MatTableDataSource } from '@angular/material/table';
import { UtilsService } from 'src/app/shared/services/utils/services/utils.service';
import { EventFormGroupMapperService } from '../../../shared/services/event/mapper/event-mapper.service';
import { DataModel } from 'src/app/shared/services/utils/modal/data-model';
import { ConfirmModalComponent } from 'src/app/shared/@component/confirm-modal/confirm-modal.component';
import { NotifyService } from 'src/app/shared/services/notify/notify.service';
import { MessageEnum } from 'src/app/shared/services/utils/enum/message-enum';
import { ActionsEnum } from 'src/app/shared/services/utils/enum/actions-enum';
import { UserEventsViewComponent } from '../user-events-view/user-events-view.component';
import { StorageService } from 'src/app/shared/services/storage/storage.service';

@Component({
    selector: 'app-creaevents-list-view',
    templateUrl: './events-list-view.component.html',
    styleUrls: ['./events-list-view.component.css'],
    standalone: false
})
export class EventsListViewComponent implements OnInit, AfterViewInit {
  dataSource: any = [];
  isLoading = false;
  isGlobalLoading = false;
  edithColumnElement: any;
  modalObject: any;
  dataMapper = new DataModel();
  userId!: number;
  joinColor!: string;
  primaryColor!: string;
  errorColor!: string;
  displayedColumns: string[] = ['name', 'address', 'eventTypeName', 'date', 'numberOfParticipant', "actions"];
  @ViewChild(MatPaginator) paginator = MatPaginator;
  @ViewChild(MatSort) sort = MatSort;
  modalDatas: any = [];
  ngAfterViewInit() {

  }
  constructor(private _matDialog: MatDialog,
    private _eventApiService: EventApiService,
    public _utilsService: UtilsService,
    private _eventformGroupMapperService: EventFormGroupMapperService,
    private _notifyService: NotifyService,
    private _storageService: StorageService,

  ) { }

  ngOnInit(): void {
    this.userId = this._storageService.loadProfileInfos().userId;
    this.getListEventByUserId(this.userId);
  }


  /* Create or edtih modal */
  onCreate(cellValues?: any, action?: any) {
    this.dataMapper.formGroupMapper = cellValues ? this._eventformGroupMapperService.mapCellToFormGroup(cellValues) : '';
    this.dataMapper.action = action ? action : ActionsEnum.CREATE;
    const dialogRef = this._matDialog.open(EventsCreateViewComponent, {
      height: '530px',
      width: '650px',
      data: this.dataMapper,
      panelClass: 'custom-modalbox'// Utilisez la classe personnalisée ici
    });
    dialogRef.afterClosed().subscribe(result => {
      if (result == ActionsEnum.CONFIRM) {
        // refresh table
        this.getListEventByUserId(this.userId);
      }
    });
  }

  /** Edit an event */
  onEdit(cellValues: any) {
    this.onCreate(cellValues, ActionsEnum.UPDATE);
  }

  onJoinEvent(cellValues: any) {
    cellValues.eventId = cellValues.id;
    this.openConfirmDialogComponent(cellValues, ActionsEnum.JOIN);
  }

  onCanceled(cellValues: any) {
    cellValues.isDeleted = true;
    this.openConfirmDialogComponent(cellValues, ActionsEnum.CANCEL);
  }


  /* Create or edtih modal */
  onCheckListParticipant(cellValues?: any) {
    if (cellValues) {
      this.dataMapper.formGroupMapper = cellValues ? this._eventformGroupMapperService.mapCellToFormGroup(cellValues) : '';
    }
    const dialogRef = this._matDialog.open(UserEventsViewComponent, {
      height: '700px',
      width: '1150px',
      data: cellValues,
      panelClass: 'custom-modalbox'// Utilisez la classe personnalisée ici
    });
    dialogRef.afterClosed().subscribe(result => {
      if (result == ActionsEnum.SUCCESS) {
        // refresh table
        this.getListEventByUserId(this.userId);
      }
    });
  }


  /** Confirm Join Or Cancel Event modal */
  openConfirmDialogComponent(cellValues?: any, action?: string) {

    this.getPopupContents(action);

    const dialogRef = this._matDialog.open(ConfirmModalComponent, {
      width: '400px',
      height: '165px',
      data: this.modalDatas,
      panelClass: 'custom-modalbox'// Utilisez la classe personnalisée ici
    });

    dialogRef.afterClosed().subscribe(result => {

      if (result == ActionsEnum.CONFIRM) {
        // Action de confirmation
        this.updateEvent(cellValues);
        dialogRef.close();

      } else {
        // Action annulée ou autre action
      }
    });
  }


  /** Update Event */
  updateEvent(cellValues: any) {
    // build data
    this.isLoading = true;
    this._eventApiService.updateEvent(cellValues)
      .subscribe({
        next: (resp) => {
          this._notifyService.openSnackBar(MessageEnum.Success, false);
          this.getListEventByUserId(this.userId);
          this.isLoading = false;
        },
        error: (e) => {
          this.isLoading = false;
        }
      });
  }
  /** Get All list event */
  getListEventByUserId(userId: number): void {
    this.isGlobalLoading = true;
    // build data
    this._eventApiService.getAllEventById(userId)
      .subscribe({
        next: (resp) => {
          this.dataSource = new MatTableDataSource<EventDto>(resp ? resp : []);
          this.dataSource.paginator = this.paginator;
          this.dataSource.sort = this.sort;
          this.isGlobalLoading = false;
        },
        error: (e) => {
          this.isGlobalLoading = false;
        }
      });

  }

  getPopupContents(action: any) {
    switch (action) {
      case ActionsEnum.CANCEL:
        this.modalDatas.messageContent = 'Voulez-vous vraiment supprimer l\'évènement ?';
        break;
      case ActionsEnum.JOIN:
        this.modalDatas.messageContent = 'Voulez-vous vraiment participer à cet evenement ?';
        break;
    }
  }

  public getJoinColor(isRegistered: boolean) {
    return isRegistered ? this._utilsService.getErrorColor() : this._utilsService.getBlueColor();
  }

  public getPrimaryColor() {
    this.primaryColor = this._utilsService.getPrimaryColor();
  }

  public getErrorColor() {
    this.errorColor = this._utilsService.getErrorColor();
  }

  // Fonction de recherche
  applyFilter(filterValue: string) {
    this.dataSource.filter = filterValue.trim().toLowerCase();

  }

  
}

