import { Component, OnInit, ViewChild } from '@angular/core';
import { MatDialog as MatDialog, MatDialogRef as MatDialogRef } from '@angular/material/dialog';
import { ClientsCreateViewsComponent } from '../clients-create-views/clients-create-views.component';
import { ClientService } from 'src/app/shared/services/client/client.service';
import { MatTableDataSource as MatTableDataSource } from '@angular/material/table';
import { MatPaginator as MatPaginator } from '@angular/material/paginator';
import { MatSort } from '@angular/material/sort';
import { Client } from 'src/app/models/client/client';
import { ConfirmModalComponent } from 'src/app/shared/@component/confirm-modal/confirm-modal.component';
import { ActionsEnum } from 'src/app/shared/services/utils/enum/actions-enum';

@Component({
    selector: 'app-clients-list-view',
    templateUrl: './clients-list-view.component.html',
    styleUrls: ['./clients-list-view.component.css'],
    standalone: false
})
export class ClientsListViewComponent implements OnInit {

  isGlobalLoading = false;
  dataSource: any = [];
  displayedColumns: string[] = ['logo', 'name','commercial', 'numberOfConsultant', 'actions'];
  @ViewChild(MatPaginator) paginator = MatPaginator;
  @ViewChild(MatSort) sort = MatSort;
  modalDatas: any = [];
  constructor(private _matDialog: MatDialog, public clientService: ClientService) {
  }

  ngOnInit(): void {
    this.getClients();
  }


  openDialog() {
    const dialogRef = this._matDialog.open(ClientsCreateViewsComponent, {
      height: '620px',
      width: '1000px',
      disableClose: true,
      closeOnNavigation: true
    });
    dialogRef.afterClosed().subscribe(result => {
      this.getClients();
    });
  }

  openEditDialog(idClient: any) {
    const dialogRef = this._matDialog.open(ClientsCreateViewsComponent, {
      height: '670px',
      width: '1000px',
      disableClose: true,
      closeOnNavigation: true,
      data: {
        id: idClient,
      }
    });
    dialogRef.afterClosed().subscribe(result => {
      this.getClients();
    });
  }

  getClients() {
    this.isGlobalLoading = true;
    // build data
    this.clientService.getClients()
      .subscribe({
        next: (resp: any) => {

          console.log(" resp ===> ",resp)

          this.dataSource = new MatTableDataSource<any>(resp ? resp : []);
          this.dataSource.paginator = this.paginator;
          this.dataSource.sort = this.sort;
          this.isGlobalLoading = false;
        },
        error: (e) => {
          this.isGlobalLoading = false;
        }
      });
  }

  getLogo(logo: String, idClient: number): String {
    if (logo) {
      return this.clientService.getLogo(logo, idClient)
    }
    return "assets/images/default-user.jpg"
  }

  getCommerciaux(list: Array<any>): String {
    return list.join();
  }

  // Fonction de recherche
  applyFilter(filterValue: string) {
    this.dataSource.filter = filterValue.trim().toLowerCase();
  }

  openModalDeleteClient(client: Client) {
    this.modalDatas.messageContent = 'Voulez-vous vraiment supprimer ce client ?';
    const dialogRef = this._matDialog.open(ConfirmModalComponent, {
      width: '400px',
      height: '165px',
      data: this.modalDatas,
      panelClass: 'custom-modalbox'// Utilisez la classe personnalisée ici
    });
    dialogRef.afterClosed().subscribe(result => {
      if (result == ActionsEnum.CONFIRM) {
        // Action de confirmation
        this.clientService.deleteClient(client.id)
          .subscribe({
            next: (resp: any) => {
              this.getClients();
            },
            error: (e) => {
            }
          });
        dialogRef.close();
      } else {
        // Action annulée ou autre action
      }
    });
  }


}

