import { Component, OnInit } from '@angular/core';
import { FormControl, FormGroup, Validators } from '@angular/forms';
import { UserService } from '../../shared/services/user/user.service';
import { NotifyService } from '../../shared/services/notify/notify.service';
import { MessageEnum } from '../../shared/services/utils/enum/message-enum';
import { Router } from '@angular/router';
import { MyErrorStateMatcher } from 'src/app/shared/services/utils/error-matcher/my-error-state-matcher';

@Component({
    selector: 'app-login',
    templateUrl: './login.component.html',
    styleUrls: ['./login.component.css'],
    standalone: false
})
export class LoginComponent implements OnInit {
  formControl: any;
  formValidators = false;
  isPassVisible: boolean = false;
  isLoading = false;
  isForgetPassword: boolean = false;
  isForgetPasswordInsert: boolean = false;
  matcher = new MyErrorStateMatcher();
  copyright = 'Omnibase';
  copyrightDate: string =
    new Date().getFullYear() == 2022
      ? '2022'
      : '2022 - ' + new Date().getFullYear;

  hidePassword: boolean = true;


  constructor(public _userService: UserService,
    private _notifyService: NotifyService,
    private router: Router) {

    this.formControl = new FormGroup({
      email: new FormControl('',
        [Validators.pattern('^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-z]+$'),
        Validators.required,
        ]),
      password: new FormControl('', Validators.required,),
    });

  }


  togglePasswordVisibility() {
    this.hidePassword = !this.hidePassword;
  }


  ngOnInit(): void {

  }

  onSubmit() {
    // stop here if form is invalid
    if (this.formControl.invalid) {
      return;
    }
    // build data
    this.isLoading = true;
    this._userService.login(this.formControl.value)
      .subscribe({
        next: resp => {
          this._notifyService.openSnackBar(MessageEnum.BIENVENUE, false);
          this.isLoading = false;
          this.router.navigateByUrl('/dashboard');
          this._userService.loadProfile(resp);
        },
        error: resp => {
          let causeError = resp?.error?.cause?.cause?.message ? resp.error.cause.cause.message : resp.error.message;
          this._notifyService.openSnackBar(causeError ? MessageEnum.BAD_CREDENTIALS : MessageEnum.ERROR_COMMUNICATION, true);
          this.isLoading = false;
        }
      });

  }


}

