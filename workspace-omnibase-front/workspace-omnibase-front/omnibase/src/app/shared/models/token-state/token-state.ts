
export class TokenState {
    name!: string;
    accessToken!: string;
    isAuthenticated: boolean = false;
    roles: any;
    username: string = "";
    id!: number;
    avatar!: string;
    constructor() {
    }
}

