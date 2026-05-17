import { HttpClient } from '@angular/common/http';
import { Component } from '@angular/core';
import { RouteConfigLoadEnd, RouteConfigLoadStart, Router, RouterEvent } from '@angular/router';
import { NgxPermissionsService } from 'ngx-permissions';
import { StorageService } from './shared/services/storage/storage.service';

@Component({
    selector: 'app-root',
    templateUrl: './app.component.html',
    styleUrls: ['./app.component.css'],
    standalone: false
})
export class AppComponent {
  title = 'omnibase';
  loadingRoute = false;
  asyncLoadCount = 0;
  constructor(private router: Router,
    private _storageService: StorageService,
               private _http: HttpClient) {
    this.router.events.subscribe((event:any = RouterEvent) => {
      if (event instanceof RouteConfigLoadStart) {
        this.asyncLoadCount++;
      } else if (event instanceof RouteConfigLoadEnd) {
        this.asyncLoadCount--;
      }
      this.loadingRoute = !!this.asyncLoadCount;
      window.scrollTo(0, 0);
    });
  }

  ngOnInit(){
    this._storageService.getListPermissions();
  }
}

