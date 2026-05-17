import { NgModule } from '@angular/core';
import { ParametrageComponent } from './parametrage.component';
import { RouterModule, Routes } from '@angular/router';
import { GestionRolesComponent } from './gestion-roles/gestion-roles.component';
import { GestionTeamsComponent } from './gestion-teams/gestion-teams.component';
import { GestionAddressComponent } from './gestion-address/gestion-address.component';
import { GestionSkillListComponent } from './gestion-skill/gestion-skill-list/gestion-skill-list.component';
import { GestionUserListComponent } from './gestion-user/gestion-user-list/gestion-user-list.component';
import { GestionUserPermissionsListComponent } from './gestion-user/gestion-user-permissions-list/gestion-user-permissions-list.component';
import { GestionUserPermissionsViewComponent } from './gestion-user/gestion-user-permissions-view/gestion-user-permissions-view.component';
import { GestionFonctionsListComponent } from './gestion-fonctions/gestion-fonctions-list/gestion-fonctions-list.component';
import { GestionAgencesListComponent } from './gestion-agences/gestion-agences-list/gestion-agences-list.component';


const adminRoutes: Routes = [
  {
    path: '',
    component: ParametrageComponent,
    children: [
      { path: 'roles-management', component: GestionRolesComponent },
      { path: 'permission-management', component: GestionUserPermissionsListComponent },
      { path: 'team-management', component: GestionTeamsComponent },
      { path: 'function-management', component: GestionFonctionsListComponent },
      { path: 'skill-management', component: GestionSkillListComponent },
      { path: 'address-management', component: GestionAddressComponent },
      { path: 'user-management', component: GestionUserListComponent },
      {path: 'user-permission-view/:id',component: GestionUserPermissionsViewComponent},
      {path: 'agency-management',component: GestionAgencesListComponent},
    ]
  }
];

@NgModule({
  imports: [RouterModule.forChild(adminRoutes)],
  exports: [RouterModule]
})
export class AdminRoutingModule {
}


