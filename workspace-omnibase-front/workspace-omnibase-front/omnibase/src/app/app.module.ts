import { NgModule } from '@angular/core';
import { BrowserModule } from '@angular/platform-browser';

import { AppComponent } from './app.component';
import { AppRoutingModule } from "./app-routing.module";
import { BrowserAnimationsModule } from "@angular/platform-browser/animations";
import { MAT_DIALOG_DEFAULT_OPTIONS as MAT_DIALOG_DEFAULT_OPTIONS, MatDialogModule as MatDialogModule } from '@angular/material/dialog';
import { HTTP_INTERCEPTORS, provideHttpClient, withInterceptorsFromDi } from '@angular/common/http';
import { ConfirmModalComponent } from './shared/@component/confirm-modal/confirm-modal.component';
import { MatIconModule } from '@angular/material/icon';
import { MatButtonModule as MatButtonModule } from '@angular/material/button';
import { MatProgressSpinner as MatProgressSpinner, MatProgressSpinnerModule as MatProgressSpinnerModule } from '@angular/material/progress-spinner';
import { FooterComponent } from './layout/footer/footer.component';
import { HeaderComponent } from './layout/header/header.component';
import { TemplateLayoutComponent } from './layout/template-layout/template-layout.component';
import { MatSnackBar as MatSnackBar } from '@angular/material/snack-bar';
import { AppHttpInterceptor } from './shared/interceptors/app-http.interceptor';
import { MatMenuModule as MatMenuModule } from '@angular/material/menu';
import { NgxPermissionsModule } from 'ngx-permissions';
import { PermissionsService } from './shared/services/permissions/permissions.service';
import { SharedModule } from './shared/shared.module';

@NgModule({ declarations: [
        AppComponent,
        ConfirmModalComponent,
        FooterComponent,
        HeaderComponent,
        TemplateLayoutComponent,
    ],
    exports: [
        NgxPermissionsModule
    ],
    bootstrap: [AppComponent], imports: [BrowserModule,
        BrowserAnimationsModule,
        AppRoutingModule,
        MatDialogModule,
        MatIconModule,
        MatButtonModule,
        MatDialogModule,
        MatMenuModule,
        MatProgressSpinnerModule,
        SharedModule,
        // Specify your library as an import
        NgxPermissionsModule.forRoot()], providers: [
        { provide: MAT_DIALOG_DEFAULT_OPTIONS, useValue: { hasBackdrop: false } },
        { provide: HTTP_INTERCEPTORS, useClass: AppHttpInterceptor, multi: true },
        MatSnackBar, PermissionsService,
        provideHttpClient(withInterceptorsFromDi())
    ] })
export class AppModule { }

