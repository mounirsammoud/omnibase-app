import { Address } from "src/app/shared/models/adresse/address";
import { Contact } from "src/app/shared/models/contact/contact";

export class Client {
    id!: number;
    name!: string | null;
    nombreConsultants!: number | null
    phone!: string | null;
    logo!: string | null;
    commercials: any = [];
    file!: any | null;
    address!: Array<Address> | null;
    contacts!: Array<Contact> | null;
    constructor() {
    }
}

