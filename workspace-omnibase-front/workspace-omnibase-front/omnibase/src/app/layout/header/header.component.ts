import { Component, OnInit } from '@angular/core';
import { StorageService } from 'src/app/shared/services/storage/storage.service';
import { UserService } from 'src/app/shared/services/user/user.service';
import { PermissionsEnum } from 'src/app/shared/services/utils/enum/permissions-enum';

@Component({
    selector: 'app-header',
    templateUrl: './header.component.html',
    styleUrls: ['./header.component.css'],
    standalone: false
})
export class HeaderComponent implements OnInit {
  decodedJwt : any;
  VIEW_PARAMETRAGE = PermissionsEnum.VIEW_PARAMETRAGE;
  VIEW_DASHBOARD = PermissionsEnum.VIEW_DASHBOARD;
  VIEW_CONSULTANT = PermissionsEnum.VIEW_CONSULTANT;
  VIEW_ADMINISTRATION = PermissionsEnum.VIEW_ADMINISTRATION;
  VIEW_CLIENT = PermissionsEnum.VIEW_CLIENT;
  VIEW_EVENT = PermissionsEnum.VIEW_EVENT;
  profilePicture! : any ;
  constructor(public _userService: UserService,
    private _storageService: StorageService
    ) { }

  ngOnInit(): void {
     this.decodedJwt = this._storageService.loadProfileInfos();
     this.profilePicture = this.getPhotoUser(this.decodedJwt?.userId, this.decodedJwt?.profilePath);
  }


  handleLogout() {
    this._userService.logout();
  }

  getPhotoUser(idUser: String, avatar: String): any {
    if (avatar) {
      return this._userService.getPhoto(idUser, avatar)
    }
    return null;
  }

}

