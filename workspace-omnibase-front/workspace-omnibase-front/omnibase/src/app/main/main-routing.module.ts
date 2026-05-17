import { NgModule } from "@angular/core";
import { RouterModule, Routes } from "@angular/router";
import { ClientsListViewComponent } from "./clients-views/clients-list-view/clients-list-view.component";
import { ConsultantsListViewComponent } from "./consultants-views/consultants-list-view/consultants-list-view.component";
import { AdministrationListViewComponent} from "./administration-views/administration-list-view/administration-list-view.component";
import { ConsultantViewComponent } from "./consultants-views/consultant-view/consultant-view.component";
import { ClientViewComponent } from "./clients-views/client-view/client-view.component";
import { EventsListViewComponent } from "./events-views/events-list-view/events-list-view.component";
import { CreateUserComponent } from "./consultants-views/create-user/create-user.component";
import { NotAuthorizedComponent } from "./not-authorized/not-authorized.component";
import { DashboardComponent } from "./dashboard/dashboard.component";
import { AdministrationViewComponent} from "./administration-views/administration-view/administration-view.component";
import { FormationListViewComponent } from "./formation-views/formation-list-view/formation-list-view.component";
import { FormationDetailViewComponent } from "./formation-views/formation-detail-view/formation-detail-view.component";
import { CertificationListViewComponent } from "./certification-views/certification-list-view/certification-list-view.component";
import { CertificationDetailViewComponent } from "./certification-views/certification-detail-view/certification-detail-view.component";

const mainRoutes: Routes = [
  {
    path: 'clients',
    component: ClientsListViewComponent
  },
  {
    path: 'clients/:id',
    component: ClientViewComponent
  },
  {
    path: 'consultants',
    component: ConsultantsListViewComponent
  },
  {
    path: 'consultants',
    children: [{
      path: 'create', component: CreateUserComponent
    }, {
      path: 'edit/:id', component: CreateUserComponent,
    }]
  },
  {
    path: 'consultants/:id',
    component: ConsultantViewComponent
  },
  {
    path: 'administrations',
    component: AdministrationListViewComponent
  },
  {
    path: 'administrations/:id',
    component: AdministrationViewComponent
  },
  {
    path: 'events',
    component: EventsListViewComponent
  },
  {
    path: 'formation',
    component: FormationListViewComponent
  },
  {
    path: 'formation/:id',
    component: FormationDetailViewComponent
  },
  {
    path: 'certification',
    component: CertificationListViewComponent
  },
  {
    path: 'certification/:id',
    component: CertificationDetailViewComponent
  },
  {
    path: 'setting',
    loadChildren: () => import('./parametrage/parametrage.module').then(m => m.AdminModule)
  },
  {
    path: 'not-authorized',
    component: NotAuthorizedComponent
  },
  {
    path: 'dashboard',
    component: DashboardComponent
  },

];

@NgModule({
  imports: [RouterModule.forChild(mainRoutes)],
  exports: [RouterModule]
})
export class MainRoutingModule {
}
