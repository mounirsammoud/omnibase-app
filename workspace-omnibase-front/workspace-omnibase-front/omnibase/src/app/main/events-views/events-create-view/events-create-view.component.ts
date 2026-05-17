import { Component, Inject, OnInit } from '@angular/core';
import { FormGroup } from '@angular/forms';
import { MyErrorStateMatcher } from 'src/app/shared/services/utils/error-matcher/my-error-state-matcher';
import { EventApiService } from '../../../shared/services/event/event-api.service';
import { MatSnackBarHorizontalPosition as MatSnackBarHorizontalPosition, MatSnackBarVerticalPosition as MatSnackBarVerticalPosition } from '@angular/material/snack-bar';
import { MAT_DIALOG_DATA as MAT_DIALOG_DATA, MatDialog as MatDialog, MatDialogRef as MatDialogRef } from '@angular/material/dialog';
import { NotifyService } from 'src/app/shared/services/notify/notify.service';
import { MessageEnum } from 'src/app/shared/services/utils/enum/message-enum';
import { EventFormGroupMapperService } from '../../../shared/services/event/mapper/event-mapper.service';
import { ActionsEnum } from 'src/app/shared/services/utils/enum/actions-enum';
import { DatePipe } from '@angular/common';
import { MAT_DATE_LOCALE } from '@angular/material/core';



@Component({
    selector: 'app-events-create-view',
    templateUrl: './events-create-view.component.html',
    styleUrls: ['./events-create-view.component.css'],
    providers: [
        { provide: MAT_DATE_LOCALE, useValue: 'fr-GB' }
    ],
    standalone: false
})
export class EventsCreateViewComponent implements OnInit {
  registerForm!: FormGroup;
  submitted = false;
  isLoading = false;
  eventTypeList: any = [];;

  matcher = new MyErrorStateMatcher();
  horizontalPosition: MatSnackBarHorizontalPosition = 'right';
  verticalPosition: MatSnackBarVerticalPosition = 'top';
  formControl: any;

  constructor(private _eventApiService: EventApiService,
    private _matDialog: MatDialog,
    private _notifyService: NotifyService,
    @Inject(MAT_DIALOG_DATA) public data: any,
    private _eventformGroupMapperService: EventFormGroupMapperService,
    public dialogRef: MatDialogRef<EventsCreateViewComponent>,
    private datePipe: DatePipe
  ) { }

  ngOnInit(): void {
    this.getListEventType();
    this.formControl = this.data?.formGroupMapper
      ? this.data.formGroupMapper
      : this._eventformGroupMapperService.formGroupMapper();
  }

  onSubmit() {
    // stop here if form is invalid
    if (this.formControl.invalid) {
      return;
    }
    if (this.data.action == ActionsEnum.UPDATE) {
      this.updateEvent();
    } else {
      this.createEvent();
    }
    this.dialogRef.close(ActionsEnum.CONFIRM);
  }

  /**  Create Event */
  createEvent() {
    this.isLoading = true;
    this._eventApiService.createEvent(this.formControl.value)
      .subscribe({
        next: () => {
          this._notifyService.openSnackBar(MessageEnum.Success, false);
          this.isLoading = false;
        },
        error: (resp) => {
          this.isLoading = false;
        }
      });

  }

  /**  Update Event */

  updateEvent() {
    this.isLoading = true;
    this._eventApiService.updateEvent(this.formControl.value)
      .subscribe({
        next: (resp) => {
          this._notifyService.openSnackBar(MessageEnum.Success, false);
          this.isLoading = false;
        },
        error: (resp) => {
          this.isLoading = false;
        }
      });
  }

  /** Get List type event */
  getListEventType() {
    // build data
    this._eventApiService.getAllEventType()
      .subscribe({
        next: (resp) => {
          this.eventTypeList = resp ? resp : [];
        },
        error: (resp) => {
        }
      });
  }
  
}

