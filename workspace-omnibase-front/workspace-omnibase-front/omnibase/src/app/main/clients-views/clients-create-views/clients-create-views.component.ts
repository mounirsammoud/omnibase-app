import { Component, OnInit, Optional, Inject } from '@angular/core';
import { MyErrorStateMatcher } from 'src/app/shared/services/utils/error-matcher/my-error-state-matcher';
import { FormControl, FormGroup, Validators } from '@angular/forms';
import { UserService } from 'src/app/shared/services/user/user.service';
import { Client } from 'src/app/models/client/client';
import { ClientService } from 'src/app/shared/services/client/client.service';
import { MAT_DIALOG_DATA as MAT_DIALOG_DATA, MatDialogRef as MatDialogRef } from '@angular/material/dialog';
import { Address } from 'src/app/shared/models/adresse/address';
import { FonctionEnum } from 'src/app/shared/services/utils/enum/fonction-enum';
import { Contact } from 'src/app/shared/models/contact/contact';

@Component({
    selector: 'app-clients-create-views',
    templateUrl: './clients-create-views.component.html',
    styleUrls: ['./clients-create-views.component.css'],
    standalone: false
})

export class ClientsCreateViewsComponent implements OnInit {
  contactClientList = [];
  displayedColumns: string[] = ['position', 'lastName', 'firstName', 'email'];
  submitted = false;
  matcher = new MyErrorStateMatcher();
  nomFichier = 'Choisir votre fichier';
  imageData: any;
  commercials: any = []
  functions: any = []
  addresses: any = []
  contacts: any = []
  teams: any = [];
  client!: Client | any;
  fileLogo: any;
  addressError = false;
  contactError = false;
  idClient: any;
  useForEdit = false;
  // filesData: any = [];
  formControl = new FormGroup({
    // Infos client
    name: new FormControl('', [Validators.required]),
    phone: new FormControl('',
      [Validators.required,
      Validators.minLength(10),
      Validators.maxLength(10),
      Validators.pattern(/^([0-9]*)$/),]),
    commercial: new FormControl<string[]>([], [Validators.required]),
    nombreConsultants: new FormControl(),
    // Adresse Client
    street: new FormControl(null),
    city: new FormControl(null),
    zipCode: new FormControl(null,
      [Validators.minLength(5),
      Validators.maxLength(5),
      Validators.pattern(/^([0-9]*)$/)]),
    firstName: new FormControl(null),
    email: new FormControl('', [
      Validators.pattern('^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-z]+$'),
    ]),
    phoneNumber: new FormControl(null),


    // Contact Client
    /* firstNameContactClient: new FormControl('', [Validators.required]),
     lastNameContactClient: new FormControl('', [Validators.required]),
     phoneContactClient: new FormControl('', [
       Validators.required,
       Validators.minLength(10),
       Validators.maxLength(10),
       Validators.pattern(/^([0-9]*)$/),
     ]),
     emailContactClient: new FormControl('', [
       Validators.pattern('^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-z]+$'),
       Validators.required,
     ]),
     function: new FormControl('', [Validators.required]),
     teamContactClient: new FormControl('', [Validators.required]),*/
  });

  constructor(private userService: UserService, private clientService: ClientService, private dialogRef: MatDialogRef<ClientsCreateViewsComponent>,
    @Optional() @Inject(MAT_DIALOG_DATA) public data: any,) {
    this.idClient = data?.id;
  }

  ngOnInit(): void {
    if (this.idClient) {
      this.useForEdit = true;
      this.getClient(this.idClient);
    }
  }
  ngAfterViewInit() {
    this.getUsers();
  }

  private setFileLogo(client: Client) {
    client.file = new Object();
    client.file.fileBase64 = this.fileLogo.fileBase64;
    client.file.fileName = this.fileLogo.fileName;
    client.file.extension = this.fileLogo.extension;
  }

  private saveClient(client: Client) {
    this.clientService.createClient(client).subscribe(resultat => {
      if (resultat.body) {
        this.dialogRef.close()
      }
    });
  }

  onSubmit() {
    this.submitted = true;
    if (this.formControl.invalid) {
      return;
    }
    if (this.addresses.length == 0) {
      this.addressError = true;
      return;
    }
    this.client = new Client();
    this.buildClient(this.client);
    if (this.useForEdit) {
      this.updateClient(this.client);
    } else {
      this.saveClient(this.client);
    }
  }

  private buildClient(client: Client) {
    client.name = this.formControl.controls.name.value;
    client.phone = this.formControl.controls.phone.value;
    client.nombreConsultants = this.formControl.controls.nombreConsultants.value;
    client.commercials = this.formControl.controls.commercial?.value?.map((id) => ({ id }));
    client.address = this.addresses;
    client.contacts = this.contacts
    if (this.fileLogo) {
      this.setFileLogo(client);
    }
  }

  processFilePhoto(event: any, doc?: any) {
    const reader = new FileReader();
    const file = event.target.files[0];
    reader.onload = (readerEvent) => {
      const data = (readerEvent.target as any).result;
      this.nomFichier = file.name;
      this.imageData = data.split('.')[0];
      const fileDatas = file.name.split('.');
      this.fileLogo = {
        fileName: fileDatas[0] ? fileDatas[0].replace(/ /g, '_') : '',
        extension: fileDatas[fileDatas.length - 1],
        fileBase64: data.split(',')[1],
      };
      event.stopPropagation();
    };
    reader.readAsDataURL(event.target.files[0]);
    event.preventDefault();
  }

  getUsers() {
    const functions = [FonctionEnum.COMMERCIAL, FonctionEnum.AGENCY_DIRECTOR, FonctionEnum.CTO];
    this.userService.getUsersByFunction(functions).subscribe(result => {
      this.commercials = result;
    })
  }

  getClient(id: any) {
    this.clientService.getById(id).subscribe(result => {
      this.client = result;
      this.formControl.controls.name.setValue(this.client.name);
      this.formControl.controls.phone.setValue(this.client.phone);
      this.formControl.controls.nombreConsultants.setValue(this.client.nombreConsultants);
      this.formControl.controls.commercial.setValue(this.client?.commercials?.map((commercial: { id: any; }) => commercial.id));
      this.addresses = this.client?.address ? this.client.address : [];
      this.contacts = this.client?.contacts ? this.client.contacts : [];
      if (this.client.logo) {
        this.imageData = this.clientService.getLogo(this.client.logo, id);
      }
      console.log(" this.formControl ===> ", this.formControl);
      console.log(" this.client.commercials ===> ", this.client?.commercials);
      console.log(" this.formControl.controls.commercial ===> ", this.formControl.controls.commercial);
    })
  }

  addAddress() {
    let street = this.formControl.controls.street.value;
    let city = this.formControl.controls.city.value;
    let zipCode = this.formControl.controls.zipCode.value;
    if (zipCode && city && street) {
      if (this.formControl.controls.street.valid && this.formControl.controls.city.valid && this.formControl.controls.zipCode.valid) {
        let address = new Address();
        address.street = street;
        address.city = city;
        address.zipCode = zipCode;
        this.addresses.push(address);
        this.formControl.controls.street.reset();
        this.formControl.controls.city.reset();
        this.formControl.controls.zipCode.reset();
        this.addressError = false;
      }
    }
  }

  addContact() {
    let firstName = this.formControl.controls.firstName.value;
    let email = this.formControl.controls.email.value;
    let phoneNumber = this.formControl.controls.phoneNumber.value;
    if (firstName && email && phoneNumber) {
      if (this.formControl.controls.firstName.valid && this.formControl.controls.email.valid && this.formControl.controls.phoneNumber.valid) {
        let contact = new Contact();
        contact.firstName = firstName;
        contact.email = email;
        contact.phone = phoneNumber;
        this.contacts.push(contact);
        this.formControl.controls.firstName.reset();
        this.formControl.controls.email.reset();
        this.formControl.controls.phoneNumber.reset();
        this.contactError = false;
      }
    }
  }

  private updateClient(client: Client) {
    client.id = this.idClient;
    this.clientService.updateClient(client).subscribe(resultat => {
      if (resultat) {
        this.dialogRef.close()
        this.getUsers();
      }
    });
  }

  public onDeleteAdress(adressClient: any) {
    this.addresses = this.addresses.filter((addr: { id: number; }) => addr.id !== adressClient.id);
  }

  public onDeleteContact(contactClient: any) {
    this.contacts = this.contacts.filter((contact: { id: number; }) => contact.id !== contactClient.id);
  }

}

