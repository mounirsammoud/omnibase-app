import { Component, OnInit, ViewChild } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { ClientService } from 'src/app/shared/services/client/client.service';
import {MatAccordion} from '@angular/material/expansion';

@Component({
    selector: 'app-client-view',
    templateUrl: './client-view.component.html',
    styleUrls: ['./client-view.component.css'],
    standalone: false
})
export class ClientViewComponent implements OnInit {

  /*client = {
      id: 1,
      name: 'Canal+',
      phone: '0122124561',
      numberOfConsultants: 15,
      logo: 'assets/images/clients-logos/canal-logo.png',
      address: [
        {
          id: 1,
          street: '50 Rue Camille Desmoulins ',
          city: 'Issy-les-Moulineaux',
          zipCode: '92130'
        },
        {
          id: 2,
          street: '100 Rue de la liberté ',
          city: 'Puteaux',
          zipCode: '92500'
        },
        {
          id: 3,
          street: '144 Rue Victor Hugo ',
          city: 'Puteaux',
          zipCode: '92500'
        }
      ],
      commercials: [
        {
          id: 1,
          firstName: 'Monica',
          lastName: 'Faria'
        }
      ],
      contacts: [
        {
          id: 1,
          firstName: 'Stéphane',
          lastName: 'Gaiardo',
          phone: '0677889966',
          email: 'stephane.gaiardo@canal-plus.com',
          position: 'Responsable',
          team: 'Studio canal'
        },
        {
          id: 2,
          firstName: 'Eric',
          lastName: 'Huynh',
          phone: '0612499443',
          email: 'eric.huynh@canal-plus.com',
          position: 'Responsable externes',
          team: 'Studio canal'
        },
        {
          id: 3,
          firstName: 'Celine',
          lastName: 'Balbo',
          phone: '0614459443',
          email: 'celine.balbo@canal-plus.com',
          position: 'Responsable',
          team: 'Pub'
        },
        {
          id: 4,
          firstName: 'Franc',
          lastName: 'Roberto',
          phone: '0612499477',
          email: 'franc.roberto@canal-plus.com',
          position: 'Responsable adjoint',
          team: 'Pub'
        },
        {
          id: 5,
          firstName: 'Amelie',
          lastName: 'Tarto',
          phone: '0712412443',
          email: 'amelie.tarto@canal-plus.com',
          position: 'Responsable',
          team: 'Cinema'
        },
        {
          id: 6,
          firstName: 'Thomas',
          lastName: 'Bello',
          phone: '0678214412',
          email: 'thomas.bello@canal-plus.com',
          position: 'Directeur service',
          team: 'Cinema'
        }
      ]
    } */
    public clientId: any;
    clientSelected: any;
    logo: any;

  constructor(private activatedRoute: ActivatedRoute, private clientService: ClientService) { }
//  @ViewChild(MatAccordion)
//  accordion: MatAccordion = new MatAccordion;
  ngOnInit(): void {
    this.clientId = this.activatedRoute.snapshot.paramMap.get('id')
    this.getClientById(this.clientId);
  }

  getClientById(clientId: any) {
    this.clientService.getById(clientId).subscribe(result => {
      this.clientSelected = result;
      this.logo = this.getLogo(this.clientSelected.logo,this.clientSelected.id);
    })
  }

  getLogo(logo: String,clientId: any): String{
    if(logo){
      return this.clientService.getLogo(logo,clientId)
    }
    return "assets/images/default-user.jpg"
  }

}

