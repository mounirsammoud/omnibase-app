import { Injectable } from '@angular/core';
import { Subject } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class DashboardRefreshService {
  private refreshRequestedSource = new Subject<string | undefined>();

  refreshRequested$ = this.refreshRequestedSource.asObservable();

  requestRefresh(reason?: string) {
    this.refreshRequestedSource.next(reason);
  }
}
