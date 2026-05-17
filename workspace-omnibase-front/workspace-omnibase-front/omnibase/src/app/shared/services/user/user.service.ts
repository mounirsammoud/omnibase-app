import { HttpClient } from "@angular/common/http";
import { Injectable } from "@angular/core";
import jwtDecode from "jwt-decode";
import { Observable } from "rxjs";
import { TokenState } from "src/app/shared/models/token-state/token-state";
import { User } from "src/app/shared/models/user/user";
import { environment } from "src/environments/environment";
import { StorageService } from "../storage/storage.service";
import { TokenEnum } from "src/app/shared/services/utils/enum/token-enum";
import { Router } from "@angular/router";

@Injectable({
    providedIn: 'root'
})
export class UserService {

    URI = environment.apiUrl + '/users';
    tokenState = new TokenState();
    apiUrl = environment.apiUrl;

    constructor(public httpClient: HttpClient,
        private _storageService: StorageService,
        private _router: Router) {
    }

    //  Get All
    getUsers() {
        return this.httpClient.get(this.URI);
    }

    // get user by id
    getById(id: any) {
        const url = this.URI + '/' + id;
        return this.httpClient.get(url);
    }

    // Save user
    createUser(user: User) {
        return this.httpClient.post<User>(this.URI, user, {
            observe: 'response',
            responseType: 'json'
        });
    }

    updateUser(user: User): Observable<any> {
        return this.httpClient
            .put(this.URI + '/' + user.id, user);
    }

    // delete user 
    deleteUser(userId: User) {
        const url = this.URI + '/' + userId;
        return this.httpClient.delete(url);
    }

    getPhoto(idUser: String, avatar: String) {
        const url = this.URI + '/' + idUser + '/' + avatar;
        return url;
    }

    //login
    public login(userDto: User): Observable<any> {
        return this.httpClient
            .post(this.URI + '/login', userDto);
    }

    /***********  Permission  ***********/


    public getAllPermission(): Observable<any> {
        return this.httpClient
            .get(this.apiUrl + '/permissions');
    }

    public createPermissions(permssionData: any): Observable<any> {
        return this.httpClient
            .post(this.apiUrl + '/permissions', permssionData)
    }


    public updatePermissions(permssionData: any): Observable<any> {
        return this.httpClient
            .put(this.apiUrl + '/permissions/' + permssionData.id, permssionData);
    }

    public deletePermissions(permissionId: number): Observable<any> {
        return this.httpClient
            .delete(this.apiUrl + '/permissions/' + permissionId);
    }

    /*
    public getAllPermissionByUserId(userId: number): Observable<any> {
        return this.httpClient
            .get(this.apiUrl + '/permissions/' + userId);
    }
    */
    public getAllPermissionWhoseUserHasNot(userId: number): Observable<any> {
        return this.httpClient
            .get(this.apiUrl + '/permissions/whoseUserHasNot/' + userId);
    }


    loadProfile(data?: any) {
        this.tokenState.isAuthenticated = true;
        this.tokenState.accessToken = data.accessToken || data.AccessToken;
        if (!this.tokenState.accessToken) {
            console.error("No access token found in login response", data);
            return;
        }
        try {
            let decodedJwt: any = jwtDecode(this.tokenState.accessToken);
            this.tokenState.username = decodedJwt.sub;
            this.tokenState.roles = decodedJwt.scope;
            this.tokenState.name = decodedJwt.name;
            this.tokenState.id = decodedJwt.userId;
            this.tokenState.avatar = decodedJwt.profilePath;
            this._storageService.saveToSessionStorage(TokenEnum.TOKEN_KEY, this.tokenState.accessToken);
        } catch (error) {
            console.error("Invalid token specified during loadProfile", error);
            this.logout();
        }
    }

    logout() {
        this.tokenState = new TokenState();
        this._storageService.removeFromSessionStorage(TokenEnum.TOKEN_KEY);
        this._router.navigateByUrl("/login")
    }

    // get user by id
    getUsersByFunction(_functions: any) {
        const url = this.URI + '/getUsersByfunction' + '/' + _functions;
        return this.httpClient.get(url);
    }

    // get user by id
    getUsersWhereFunctionNotIn(_functions: any) {
        const url = this.URI + '/getUsersWherefunctionNotIn' + '/' + _functions;
        return this.httpClient.get(url);
    }

}


