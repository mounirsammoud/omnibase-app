import { Component, Inject, OnInit, ViewChild, ViewEncapsulation } from '@angular/core';
import { EventApiService } from '../../../shared/services/event/event-api.service';
import { MatTableDataSource as MatTableDataSource } from '@angular/material/table';
import { UserEventDto } from '../../../shared/models/event/user-event-dto';
import { MatPaginator as MatPaginator } from '@angular/material/paginator';
import { MatSort } from '@angular/material/sort';
import { NotifyService } from 'src/app/shared/services/notify/notify.service';
import { MAT_DIALOG_DATA as MAT_DIALOG_DATA, MatDialog as MatDialog, MatDialogRef as MatDialogRef } from '@angular/material/dialog';
import { UtilsService } from 'src/app/shared/services/utils/services/utils.service';
import { UserService } from 'src/app/shared/services/user/user.service';

@Component({
    selector: 'app-user-events-view',
    templateUrl: './user-events-view.component.html',
    styleUrls: ['./user-events-view.component.css'],
    standalone: false
})
export class UserEventsViewComponent implements OnInit {
  isGlobalLoading = false;
  dataSource: any = [];

  displayedColumns: string[] = ['userAvatar', 'userFirstName', 'userLastName'];
  @ViewChild(MatPaginator) paginator = MatPaginator;
  @ViewChild(MatSort) sort = MatSort;

  constructor(private _eventApiService: EventApiService,
    private _notifyService: NotifyService,
    @Inject(MAT_DIALOG_DATA) public data: any,
    public dialog: MatDialog,
    public dialogRef: MatDialogRef<UserEventsViewComponent>,
    public _utilsService: UtilsService,
    public _userService : UserService

  ) { }

  ngOnInit(): void {
    this.getListUserEvent();
  }

  /** Get All list event */
  getListUserEvent() {
    this.isGlobalLoading = true;
    // build data
    this._eventApiService.getUserEventByIdEvent(this.data.id)
      .subscribe({
        next: (resp) => {
            this.dataSource = new MatTableDataSource<UserEventDto>(resp ? resp : []);
            this.dataSource.paginator = this.paginator;
            this.dataSource.sort = this.sort;
            this.isGlobalLoading = false;
        },
        error: (e) => {
          this.isGlobalLoading = false;
        }
      });
  }

}

