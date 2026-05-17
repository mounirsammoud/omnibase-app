import { Injectable } from '@angular/core';
import { HttpRequest, HttpHandler, HttpEvent, HttpInterceptor, HttpErrorResponse, HttpResponse } from '@angular/common/http';
import { Observable, catchError, of, throwError } from 'rxjs';
import { tap } from 'rxjs/operators';
import { DashboardRefreshService } from '../services/dasboard/dashboard-refresh.service';
import { StorageService } from '../services/storage/storage.service';
import { TokenEnum } from '../services/utils/enum/token-enum';
import { Router } from '@angular/router';
import { NotifyService } from '../services/notify/notify.service';
import { MessageEnum } from '../services/utils/enum/message-enum';
import { MatDialog as MatDialog } from '@angular/material/dialog';

@Injectable()
export class AppHttpInterceptor implements HttpInterceptor {

  constructor(private _notifyService: NotifyService,
    private _storageService: StorageService,
    private _router: Router,
    private dialog: MatDialog,
    private _dashboardRefreshService: DashboardRefreshService
  ) { }


  intercept(request: HttpRequest<any>, next: HttpHandler): Observable<HttpEvent<any>> {
    let accessToken = this._storageService.getFromSessionStorage(TokenEnum.TOKEN_KEY);
    if (!request.url.includes("/users/login")) {
      if (accessToken == null || !accessToken) {
        this.romoveTokenAndRedirectToLogin("Session expirée");
      }
      let userId = this._storageService.loadProfileInfos()?.userId;
      let newBody: any;

      // Ajout du userId dans la requête
      if (request.method !== 'GET') {
        newBody = {
          ...request.body,
          userId: userId ? userId : null,
        };
      }
      // Ajout du token dans la requête si disponible
      let headers = request.headers;
      if (accessToken) {
        headers = headers.set(TokenEnum.AUTHORIZATION, TokenEnum.BEARER + accessToken);
      }
      
      let newRequest = request.clone({
        headers: headers,
        body: newBody
      });

      return next.handle(newRequest).pipe(
        tap((event: HttpEvent<any>) => {
          if (event instanceof HttpResponse) {
            if (['POST', 'PUT', 'DELETE'].includes(request.method)) {
              const url = request.url.toLowerCase();
              if (
                url.includes('/users') || 
                url.includes('/clients') || 
                url.includes('/agencies') || 
                url.includes('/skills') || 
                url.includes('/formations') || 
                url.includes('/certifications') ||
                url.includes('/user-client')
              ) {
                this._dashboardRefreshService.requestRefresh('data-modified');
              }
            }
          }
        }),
        catchError((error: HttpErrorResponse) => {
          if (!accessToken) {
            this._router.navigate(['/login']);
            this.closeAllDialogs();
          } else if ((error?.error?.hasError == "true")) {
            this.romoveTokenAndRedirectToLogin(error.error.message);
          } else {
            if (error.status === 401 || error.status === 403) {
              this._router.navigate(['/not-authorized']);
              this._notifyService.openSnackBar(MessageEnum.SESSION_DENIED, true);
            } else {
              this._notifyService.openSnackBar(error?.error?.message ? error.error.message : MessageEnum.ERROR_COMMUNICATION, true);
            }
          }

          return throwError(() => error); // Utilisation de la nouvelle signature
        })
      );
    }
    return next.handle(request);
  }

  romoveTokenAndRedirectToLogin(message: string) {
    this._storageService.removeFromSessionStorage(TokenEnum.TOKEN_KEY);
    this.closeAllDialogs();
    this._router.navigate(['/login']);
    this._notifyService.openSnackBar(message, true);
  }

  // Fermerture de tous les modals ouverts
  private closeAllDialogs(): void {
    this.dialog.closeAll();
  }


}

