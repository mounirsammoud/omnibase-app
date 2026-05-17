import { NgModule } from '@angular/core';
import { AsyncPipe, CommonModule, DatePipe, NgFor, NgIf } from '@angular/common';
import { MainRoutingModule } from "./main-routing.module"
import { MatDividerModule } from '@angular/material/divider';
import { MatInputModule as MatInputModule } from '@angular/material/input';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { MatDatepickerModule } from '@angular/material/datepicker';
import { MAT_DATE_LOCALE, MatNativeDateModule } from '@angular/material/core';
import { MatSelectModule as MatSelectModule } from '@angular/material/select';
import { MatTableModule as MatTableModule } from '@angular/material/table';
import { MatProgressSpinner as MatProgressSpinner, MatProgressSpinnerModule as MatProgressSpinnerModule } from '@angular/material/progress-spinner';
import { MatPaginatorModule as MatPaginatorModule } from '@angular/material/paginator';
import { EventFormGroupMapperService } from '../shared/services/event/mapper/event-mapper.service';
import { provideHttpClient, withInterceptorsFromDi } from '@angular/common/http';
import { SharedModule } from '../shared/shared.module';


import { ClientsListViewComponent } from './clients-views/clients-list-view/clients-list-view.component';
import { ConsultantsListViewComponent } from "./consultants-views/consultants-list-view/consultants-list-view.component";
import { AdministrationListViewComponent} from "./administration-views/administration-list-view/administration-list-view.component";
import { ConsultantViewComponent } from "./consultants-views/consultant-view/consultant-view.component";
import { ConsultantCreateViewsComponent } from './consultants-views/consultant-create-views/consultant-create-views.component';
import { AdministrationCreateViewsComponent} from './administration-views/administration-create-views/administration-create-views.component';
import { MatFormFieldModule as MatFormFieldModule } from '@angular/material/form-field';
import { ClientsCreateViewsComponent } from './clients-views/clients-create-views/clients-create-views.component';
import { CreateUserComponent } from './consultants-views/create-user/create-user.component';
import { MatCardModule as MatCardModule } from '@angular/material/card';
import { MatRadioModule as MatRadioModule } from '@angular/material/radio';
import { MatChipsModule as MatChipsModule } from '@angular/material/chips';
import { MatAutocompleteModule as MatAutocompleteModule } from '@angular/material/autocomplete';
import { MatSnackBarModule as MatSnackBarModule } from "@angular/material/snack-bar";
import { MatIconModule } from "@angular/material/icon";
import { StarRatingComponent } from "./consultants-views/star-rating/star-rating.component";
import { ClientViewComponent } from "./clients-views/client-view/client-view.component";
import { EventsListViewComponent } from './events-views/events-list-view/events-list-view.component';
import { MAT_DIALOG_DEFAULT_OPTIONS as MAT_DIALOG_DEFAULT_OPTIONS, MatDialogModule as MatDialogModule } from "@angular/material/dialog"
import { MatButtonModule as MatButtonModule } from '@angular/material/button';
import { EventsCreateViewComponent } from './events-views/events-create-view/events-create-view.component';
import { UserEventsViewComponent } from './events-views/user-events-view/user-events-view.component';
import { DeleteUserModalComponent } from './consultants-views/consultants-list-view/delete-user-modal/delete-user-modal.component';
import { NotAuthorizedComponent } from './not-authorized/not-authorized.component';
import { MatSidenavModule } from '@angular/material/sidenav';
import { MatTreeModule } from '@angular/material/tree';
import { MatProgressBarModule as MatProgressBarModule } from '@angular/material/progress-bar';
import { LoginComponent } from './login/login.component';
import { NgxPermissionsModule } from 'ngx-permissions';
import { DragDropModule } from '@angular/cdk/drag-drop';
import { AdministrationDeleteViewComponent } from './administration-views/administration-delete-view/administration-delete-view.component';
import { DashboardComponent } from './dashboard/dashboard.component';
import { HighchartsChartModule } from 'highcharts-angular';
import { AdministrationViewComponent } from './administration-views/administration-view/administration-view.component';
import { MatExpansionModule } from '@angular/material/expansion';
import { FormationListViewComponent } from './formation-views/formation-list-view/formation-list-view.component';
import { FormationCreateViewComponent } from './formation-views/formation-create-view/formation-create-view.component';
import { FormationDetailViewComponent } from './formation-views/formation-detail-view/formation-detail-view.component';
import { CertificationListViewComponent } from './certification-views/certification-list-view/certification-list-view.component';
import { CertificationCreateViewComponent } from './certification-views/certification-create-view/certification-create-view.component';
import { CertificationDetailViewComponent } from './certification-views/certification-detail-view/certification-detail-view.component';
import { MatSortModule } from '@angular/material/sort';

@NgModule({ declarations: [
        ClientsListViewComponent,
        ClientViewComponent,
        ConsultantsListViewComponent,
        AdministrationListViewComponent,
        ConsultantViewComponent,
        StarRatingComponent,
        EventsListViewComponent,
        EventsCreateViewComponent,
        ConsultantCreateViewsComponent,
        AdministrationCreateViewsComponent,
        AdministrationDeleteViewComponent,
        AdministrationViewComponent,
        ClientsCreateViewsComponent,
        CreateUserComponent,
        UserEventsViewComponent,
        DeleteUserModalComponent,
        NotAuthorizedComponent,
        LoginComponent,
        DashboardComponent,
        FormationListViewComponent,
        FormationCreateViewComponent,
        FormationDetailViewComponent,
        CertificationListViewComponent,
        CertificationCreateViewComponent,
        CertificationDetailViewComponent
    ], imports: [CommonModule,
        MainRoutingModule,
        SharedModule,
        MatSnackBarModule,
        MatIconModule,
        MatDialogModule,
        MatButtonModule,
        MatDividerModule,
        MatInputModule,
        FormsModule,
        ReactiveFormsModule,
        MatDatepickerModule,
        MatNativeDateModule,
        MatSelectModule,
        MatFormFieldModule,
        MatTableModule,
        MatCardModule,
        MatRadioModule,
        MatChipsModule,
        MatAutocompleteModule,
        MatProgressSpinnerModule,
        MatPaginatorModule,
        MatSidenavModule,
        MatTreeModule,
        MatProgressBarModule,
        MatSortModule,
        NgxPermissionsModule.forChild({
            permissionsIsolate: true,
            rolesIsolate: true
        }),
        DragDropModule,
        HighchartsChartModule,
        NgFor,
        AsyncPipe,
        MatExpansionModule], providers: [
        { provide: MAT_DIALOG_DEFAULT_OPTIONS, useValue: { disableClose: true } },
        EventFormGroupMapperService, DatePipe,
        { provide: MAT_DATE_LOCALE, useValue: 'en-GB' },
        provideHttpClient(withInterceptorsFromDi())
    ] })
export class MainModule { }
