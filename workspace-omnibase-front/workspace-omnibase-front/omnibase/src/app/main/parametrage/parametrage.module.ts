import { NgModule } from '@angular/core';
import { CommonModule, DatePipe } from '@angular/common';
import { GestionAddressComponent } from './gestion-address/gestion-address.component';
import { GestionTeamsComponent } from './gestion-teams/gestion-teams.component';
import { GestionFonctionsListComponent } from './gestion-fonctions/gestion-fonctions-list/gestion-fonctions-list.component';
import { GestionRolesComponent } from './gestion-roles/gestion-roles.component';
import { GestionPermissionsListComponent } from './gestion-permissions/gestion-permissions-list/gestion-permissions-list.component';
import { ParametrageComponent } from './parametrage.component';
import { MatSnackBarModule as MatSnackBarModule } from '@angular/material/snack-bar';
import { MatIconModule } from '@angular/material/icon';
import { MAT_DIALOG_DATA as MAT_DIALOG_DATA, MAT_DIALOG_DEFAULT_OPTIONS as MAT_DIALOG_DEFAULT_OPTIONS, MatDialogModule as MatDialogModule, MatDialogRef as MatDialogRef } from '@angular/material/dialog';
import { provideHttpClient, withInterceptorsFromDi } from '@angular/common/http';
import { FormsModule, ReactiveFormsModule } from '@angular/forms';
import { MatAutocompleteModule as MatAutocompleteModule } from '@angular/material/autocomplete';
import { MatButtonModule as MatButtonModule } from '@angular/material/button';
import { MatCardModule as MatCardModule } from '@angular/material/card';
import { MatChipsModule as MatChipsModule } from '@angular/material/chips';
import { MAT_DATE_LOCALE, MatNativeDateModule } from '@angular/material/core';
import { MatDatepickerModule } from '@angular/material/datepicker';
import { MatDividerModule } from '@angular/material/divider';
import { MatFormFieldModule as MatFormFieldModule } from '@angular/material/form-field';
import { MatInputModule as MatInputModule } from '@angular/material/input';
import { MatPaginatorModule as MatPaginatorModule } from '@angular/material/paginator';
import { MatProgressBarModule as MatProgressBarModule } from '@angular/material/progress-bar';
import { MatProgressSpinner as MatProgressSpinner, MatProgressSpinnerModule as MatProgressSpinnerModule } from '@angular/material/progress-spinner';
import { MatRadioModule as MatRadioModule } from '@angular/material/radio';
import { MatSelectModule as MatSelectModule } from '@angular/material/select';
import { MatSidenavModule } from '@angular/material/sidenav';
import { MatTableModule as MatTableModule } from '@angular/material/table';
import { MatTreeModule } from '@angular/material/tree';
import { AdminRoutingModule } from './parametrage-routing.module';
import { GestionSkillCreateComponent } from './gestion-skill/gestion-skill-create/gestion-skill-create.component';
import { GestionSkillListComponent } from './gestion-skill/gestion-skill-list/gestion-skill-list.component';
import { GestionPermissionsCreateComponent } from './gestion-permissions/gestion-permissions-create/gestion-permissions-create.component';
import { GestionUserListComponent } from './gestion-user/gestion-user-list/gestion-user-list.component';
import { GestionUserPermissionsListComponent } from './gestion-user/gestion-user-permissions-list/gestion-user-permissions-list.component';
import { AdminFormGroupMapperService } from 'src/app/shared/services/admin/mapper/admin-mapper.service';
import { GestionUserCreateComponent } from './gestion-user/gestion-user-create/gestion-user-create.component';
import { GestionUserPermissionsViewComponent } from './gestion-user/gestion-user-permissions-view/gestion-user-permissions-view.component';
import { DragDropModule } from '@angular/cdk/drag-drop';
import { GestionFonctionsCreateComponent } from './gestion-fonctions/gestion-fonctions-create/gestion-fonctions-create.component';
import { GestionAgencesCreateComponent } from './gestion-agences/gestion-agences-create/gestion-agences-create.component';
import { GestionAgencesListComponent } from './gestion-agences/gestion-agences-list/gestion-agences-list.component';



@NgModule({ declarations: [
        ParametrageComponent,
        GestionSkillListComponent,
        GestionTeamsComponent,
        GestionAddressComponent,
        GestionFonctionsListComponent,
        GestionRolesComponent,
        GestionPermissionsListComponent,
        GestionSkillCreateComponent,
        GestionPermissionsCreateComponent,
        GestionUserListComponent,
        GestionUserPermissionsListComponent,
        GestionUserCreateComponent,
        GestionUserPermissionsViewComponent,
        GestionFonctionsCreateComponent,
        GestionAgencesCreateComponent,
        GestionAgencesListComponent
    ], imports: [CommonModule,
        AdminRoutingModule,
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
        DragDropModule], providers: [
        // Empêche le faite de pouvoir cliquer à l'exterieur pour fermer la boite de dialog
        { provide: MAT_DIALOG_DEFAULT_OPTIONS, useValue: { disableClose: true } },
        { provide: MAT_DIALOG_DATA, useValue: {} },
        { provide: MatDialogRef, useValue: {} },
        DatePipe, AdminFormGroupMapperService,
        { provide: MAT_DATE_LOCALE, useValue: 'en-GB' },
        provideHttpClient(withInterceptorsFromDi()),
    ] })
export class AdminModule { }

