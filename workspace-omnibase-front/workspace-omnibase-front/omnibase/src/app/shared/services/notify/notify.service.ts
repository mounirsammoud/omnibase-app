import { Injectable } from '@angular/core';
import { MatSnackBar as MatSnackBar, MatSnackBarHorizontalPosition as MatSnackBarHorizontalPosition, MatSnackBarVerticalPosition as MatSnackBarVerticalPosition } from '@angular/material/snack-bar';

@Injectable({
  providedIn: 'root'
})
export class NotifyService {

  horizontalPosition: MatSnackBarHorizontalPosition = 'right';
  verticalPosition: MatSnackBarVerticalPosition = 'top';

  constructor(private _snackBar: MatSnackBar) { }


  getMessage = (isHasEror: boolean) => {
    return isHasEror ? 'red-notify' : 'green-notify';
  }

  // Notify function
  /*
   * message: notif message
   * isHasEror: for get notify message background color
   * duration: notify show time, default 2000 ms
   */

  openSnackBar(message: any, isHasEror: boolean, duration?: number) {
    this._snackBar.open(message, 'X', {
      horizontalPosition: this.horizontalPosition,
      verticalPosition: this.verticalPosition,
      duration: duration ? duration : 2000,
      panelClass: [this.getMessage(isHasEror)]
    });
  }



}

