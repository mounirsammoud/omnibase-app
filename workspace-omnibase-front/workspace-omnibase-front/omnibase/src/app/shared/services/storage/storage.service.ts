import { Injectable } from '@angular/core';
import jwtDecode from 'jwt-decode';
import { TokenEnum } from 'src/app/shared/services/utils/enum/token-enum';
import { PermissionsService } from '../permissions/permissions.service';

@Injectable({
  providedIn: 'root'
})
export class StorageService {

  constructor(private _permissionsService: PermissionsService) { }

  saveToSessionStorage(key: string, value: any): void {
    sessionStorage.setItem(key, JSON.stringify(value));
    // Récupération de la liste des permissions après ajout du token dans sessionStorage
    this.getListPermissions();
  }

  getFromSessionStorage(key: string): any {
    const data = sessionStorage.getItem(key);
    return data ? JSON.parse(data) : null;
  }

  removeFromSessionStorage(key: string): void {
    sessionStorage.removeItem(key);
  }

  loadProfileInfos() {
    let token: any = sessionStorage.getItem(TokenEnum.TOKEN_KEY);
    if (!token) return null;
    try {
      let decodedJwt: any = jwtDecode(token);
      return decodedJwt;
    } catch (error) {
      console.error("Error decoding token in loadProfileInfos", error);
      return null;
    }
  }

  // Récupération de la liste des permissions
  getListPermissions() {
    let token: any = sessionStorage.getItem(TokenEnum.TOKEN_KEY);
    if (!token) return [];
    try {
      let decodedJwt: any = jwtDecode(token);
      let pems = decodedJwt.scope ? decodedJwt.scope.split(',') : [];
      if (pems.length === 0) {
        console.warn("Permission loading failed or user has no permissions. Defaulting to Dashboard visibility.");
        pems = ['VIEW_DASHBOARD'];
      }
      // Ajout de la liste des permissions dans ngxPermissions
      this.setListPermissions(pems);
      return pems;
    } catch (error) {
      console.error("Error decoding token in getListPermissions", error);
      let defaultPems = ['VIEW_DASHBOARD'];
      this.setListPermissions(defaultPems);
      return defaultPems;
    }
  }

  setListPermissions(pems: any) {
    this._permissionsService.setPermissions(pems);
  }

}

