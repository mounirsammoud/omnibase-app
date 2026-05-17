import { Address } from "../adresse/address";
import { Role } from "./role";
import { Function } from "./function";
import { UserSkill } from "./user-skill";


export class User {
    id!: number;
    firstName!: string | null;
    lastName!: string | null;
    birthday!: string | null;
    address!: Address | null;
    function!: Function | null;
    avatar!: string | null;
    cv!: string | null;
    userAvatar!: any | null;
    userCv!: any | null;
    email!: string | null;
    portable!: string | null;
    gender!: string | null
    role!: Role | null;
    userSkills!: Array<UserSkill> | null;
    password!: string | null;
    dataPermission!: any | null;
    fullName!:String | null
    permissions!: any | null;
    managerId!: number;
    clientId!: number;
    clients: any = [];
    agencyId!: number;
    startDate!: string | null;
    endDate!: string | null;
    constructor() {
    }
}

