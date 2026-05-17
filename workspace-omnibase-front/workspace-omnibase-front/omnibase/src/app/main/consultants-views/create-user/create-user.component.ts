import { Component, OnInit, inject, TemplateRef, ViewChild, ElementRef } from '@angular/core';
import { FormArray, FormControl, FormGroup, FormsModule, ReactiveFormsModule, Validators } from '@angular/forms';
import { MatAutocompleteModule as MatAutocompleteModule, MatAutocompleteSelectedEvent as MatAutocompleteSelectedEvent } from '@angular/material/autocomplete';
import { COMMA, ENTER, S } from '@angular/cdk/keycodes';
import { LiveAnnouncer } from '@angular/cdk/a11y';
import { MatDialog as MatDialog } from '@angular/material/dialog';
import { UserSkill } from 'src/app/shared/models/user/user-skill';
import { User } from 'src/app/shared/models/user/user';
import { Address } from 'src/app/shared/models/adresse/address';
import { UserService } from 'src/app/shared/services/user/user.service';
import { ActivatedRoute, Router } from '@angular/router';
import { FunctionService } from 'src/app/shared/services/user/function.service';
import { RoleService } from 'src/app/shared/services/user/role.service';
import { SkillService } from 'src/app/shared/services/user/skill.service';
import { MyErrorStateMatcher } from 'src/app/shared/services/utils/error-matcher/my-error-state-matcher';
import { CdkDragDrop, moveItemInArray, transferArrayItem } from '@angular/cdk/drag-drop';
import { StorageService } from 'src/app/shared/services/storage/storage.service';
import { FonctionEnum } from 'src/app/shared/services/utils/enum/fonction-enum';
import { ClientService } from 'src/app/shared/services/client/client.service';
import { AdminService } from 'src/app/shared/services/admin/admin.service';
import { MatFormFieldModule as MatFormFieldModule } from '@angular/material/form-field';
import { MatInputModule as MatInputModule } from '@angular/material/input';
import { AsyncPipe } from '@angular/common';
import { Observable, map, startWith } from 'rxjs';
@Component({
    selector: 'app-create-user',
    templateUrl: './create-user.component.html',
    styleUrls: ['./create-user.component.css'],
    standalone: false
})
export class CreateUserComponent implements OnInit {
  imageData: any;
  managerList: any = [];
  clientList: any = [];
  userSkills: any = [];
  functions: any = [];
  roles: any = [];
  filteredSkills: any = [];
  userSkill: any;
  functionSelected: any;
  manager: any;
  client: any;
  agency: any;

  @ViewChild('skillInput', { static: false }) skillInput!: ElementRef;

  //  roleSelected: any;
  addOnBlur = true;
  readonly separatorKeysCodes = [ENTER, COMMA] as const;
  announcer = inject(LiveAnnouncer);
  submitted = false;
  matcher = new MyErrorStateMatcher();
  userSkillSelected!: UserSkill;
  fileAvatar: any;
  fileCv: any;
  filesData: any = [];
  file: any;
  isEdit: boolean = false;
  newUser: User | any;
  isLoading = false;
  loadingData = false;
  globalPermissionList: any = [];
  currentPermissionList: any = [];
  userId!: number;
  agencyList: any = [];
  @ViewChild('skillModalRef')
  skillModalRef!: TemplateRef<any>;
  filteredOptions!: Observable<any[]>;
  formControl = new FormGroup({
    firstName: new FormControl('', [Validators.required]),
    lastName: new FormControl('', [Validators.required]),
    email: new FormControl('',
      [Validators.pattern('^[a-zA-Z0-9._%+-]+@[a-zA-Z0-9.-]+\\.[a-z]+$'),
      Validators.required,
      ]),
    birthday: new FormControl(''),
    gender: new FormControl('', [Validators.required]),
    phone: new FormControl('',
      [Validators.required,
      Validators.minLength(10),
      Validators.maxLength(10),
      Validators.pattern(/^([0-9]*)$/),]),
    function: new FormControl([], Validators.required),
    //    role: new FormControl('', [Validators.required]),
    skills: new FormControl<string | any>(''),
    // consultantPhoto: new FormControl(''),
    street: new FormControl(null, [Validators.required]),
    city: new FormControl(null, [Validators.required]),
    zipCode: new FormControl(null,
      [Validators.required,
      Validators.minLength(5),
      Validators.pattern(/^([0-9]*)$/)]),
    manager: new FormControl('', [Validators.required]),
    client: new FormControl<string[]>([]),
    agency: new FormControl('', [Validators.required]),
    startDate: new FormControl(''),
    endDate: new FormControl(''),
  });
  skillControl = new FormGroup({
    rating: new FormControl('',
      [Validators.required,
      Validators.pattern(/^([0-9]*)$/),
      Validators.max(5)]
    )
  });

  constructor(public skillDialog: MatDialog, private userService: UserService, private router: Router,
    private functionService: FunctionService,
    private roleService: RoleService, private skillService: SkillService, private activatedRoute: ActivatedRoute,
    private _storageService: StorageService,
    public _clientService: ClientService,
    public _adminService: AdminService) {
  }

  ngOnInit(): void {
    let idUser: any = this.activatedRoute.snapshot.paramMap.get('id');
    this.userId = this._storageService.loadProfileInfos().userId;
    if (idUser) {
      this.loadingData = true;
      this.isEdit = true;
      this.userService.getById(idUser).subscribe(result => {
        this.newUser = result;
        this.mapUserEdit();
        this.userSkills = this.newUser?.userSkills ? this.newUser?.userSkills : [];
        this.getPhotoUser();
        this.formControl.controls.client.setValue(this.newUser?.clients?.map((client: { id: any; }) => client.id));
      })
    }
    this.filteredOptions = this.formControl.controls.skills.valueChanges.pipe(
      startWith(''),
      map(value => {
        const name = typeof value === 'string' ? value : value?.name;
        return name ? this._filter(name as string) : this.filteredSkills.slice();
      }),
    );
  }


  private _filter(value: string): string[] {
    const filterValue = value.toLowerCase();
    var test = this.filteredSkills.filter((skill: any) => skill?.name.toLowerCase().includes(filterValue));
    return test;
  }


  ngAfterViewInit() {
    this.getFunctions();
    this.getRoles();
    this.getSkills();
    this.getManagers();
    this.getClients();
    this.getListAgency();
  }

  processFilePhoto(event: any, doc?: any) {
    const reader = new FileReader();
    const file = event.target.files[0];
    this.file = file;
    reader.onload = (readerEvent) => {
      const data = (readerEvent.target as any).result;
      this.imageData = data;
      const fileDatas = file.name.split('.');
      this.fileAvatar = {
        fileName: fileDatas[0] ? fileDatas[0].replace(/ /g, '_') : '',
        extension: fileDatas[fileDatas.length - 1],
        fileBase64: data.split(',')[1],
      };
      if (this.fileAvatar) {
        this.filesData.push(this.fileAvatar);
      }
      event.stopPropagation();
    };
    reader.readAsDataURL(event.target.files[0]);
    event.preventDefault();
  }

  processFileCv(event: any, doc?: any) {
    const reader = new FileReader();
    const file = event.target.files[0];
    this.file = file;
    reader.onload = (readerEvent) => {
      const data = (readerEvent.target as any).result;
      const fileDatas = file.name.split('.');
      this.fileCv = {
        fileName: fileDatas[0] ? fileDatas[0].replace(/ /g, '_') : '',
        extension: fileDatas[fileDatas.length - 1],
        fileBase64: data.split(',')[1],
      };
      if (this.fileCv) {
        this.filesData.push(this.fileCv);
      }
      event.stopPropagation();
    };
    reader.readAsDataURL(event.target.files[0]);
    event.preventDefault();
  }

  getRoles() {
    this.roleService.getRoles().subscribe(result => {
      this.roles = result;
    })
  }

  getSkills() {
    this.skillService.getSkills().subscribe(result => {
      this.filteredSkills = result;
      console.log(" this.filteredSkills ==> ", this.filteredSkills);
    })
  }

  functionChange(event: any) {
    if (event) {
      this.functionSelected = event?.value;
    }
  }

  managerChange(event: any) {
    if (event) {
      this.manager = event?.value;
    }
  }

  clientChange(event: any) {
    if (event) {
      this.client = event?.value;;
    }
  }

  agencyChange(event: any) {
    if (event) {
      this.agency = event?.value;;
    }
  }


  onSubmit() {
    if (this.formControl.invalid) {
      return;
    }
    this.isLoading = true;
    let user = new User();
    this.buildUser(user);
    if (this.isEdit) {
      this.editUser(user);
    } else {
      this.saveUser(user);
    }
  }

  private saveUser(user: User) {
    if (this.fileAvatar) {
      this.setFileAvatar(user);
    }
    if (this.fileCv) {
      this.setFileCv(user);
    }
    this.userService.createUser(user).subscribe(resultat => {
      if (resultat) {
        this.isLoading = false;
        this.prev();
      }
    });
  }

  private setFileAvatar(user: User) {
    user.userAvatar = new Object();
    user.userAvatar.fileBase64 = this.fileAvatar.fileBase64;
    user.userAvatar.fileName = this.fileAvatar.fileName;
    user.userAvatar.extension = this.fileAvatar.extension;
  }

  private setFileCv(user: User) {
    user.userCv = new Object();
    user.userCv.fileBase64 = this.fileCv.fileBase64;
    user.userCv.fileName = this.fileCv.fileName;
    user.userCv.extension = this.fileCv.extension;
  }

  private editUser(user: User) {
    user.id = this.newUser.id;
    this.setFileInfo(user);
    this.userService.updateUser(user).subscribe(resultat => {
      if (resultat) {
        this.isLoading = false;
        this.prev();
      }
    });
  }

  private setFileInfo(user: User) {
    if (!this.fileAvatar) {
      user.avatar = this.newUser.avatar;
    } else {
      this.setFileAvatar(user);
    }
    if (!this.fileCv) {
      user.cv = this.newUser.cv;
    } else {
      this.setFileCv(user);
    }
  }

  prev() {
    this.router.navigate(["/consultants"]);
  }

  public objectComparaison = function (option: any, value: any): boolean {
    return option.id === value?.id;
  }

  private buildUser(user: User) {
    let address = new Address();
    this.buildAddress(address);
    user.address = address;
    user.firstName = this.formControl.controls.firstName.value;
    user.lastName = this.formControl.controls.lastName.value;
    user.birthday = this.formControl.controls.birthday.value;
    user.gender = this.formControl.controls.gender.value;
    user.email = this.formControl.controls.email.value;
    user.portable = this.formControl.controls.phone.value;
    user.userSkills = this.userSkills;
    user.function = this.functionSelected;
    //  user.role = this.roleSelected;
    user.permissions = this.currentPermissionList;
    this.manager = this.formControl.controls.manager?.value ? this.formControl.controls.manager.value : '';
    this.client = this.formControl.controls.client?.value ? this.formControl.controls.client.value : '';
    user.clients = this.formControl.controls.client.value?.map((id) => ({ id }));
    this.agency = this.formControl.controls.agency?.value ? this.formControl.controls.agency.value : '';
    user.clientId = parseInt(this.client?.id);
    user.managerId = parseInt(this.manager?.id);
    user.agencyId = parseInt(this.agency?.id);

  }

  private mapUserEdit() {
    this.formControl.controls.firstName.setValue(this.newUser.firstName);
    this.formControl.controls.lastName.setValue(this.newUser.lastName);
    this.formControl.controls.birthday.setValue(this.newUser.birthday);
    this.formControl.controls.gender.setValue(this.newUser.gender);
    this.formControl.controls.email.setValue(this.newUser.email);
    this.formControl.controls.phone.setValue(this.newUser.portable);
    if (this.newUser.address?.city)
      this.formControl.controls.city.setValue(this.newUser.address.city);
    if (this.newUser.address?.street)
      this.formControl.controls.street.setValue(this.newUser.address.street);
    if (this.newUser.address?.zipCode)
      this.formControl.controls.zipCode.setValue(this.newUser.address.zipCode);
    this.formControl.controls.function.setValue(this.newUser.function);
    //   this.formControl.controls.role.setValue(this.newUser.role);
    this.functionSelected = this.newUser.function;
    //  this.roleSelected = this.newUser.role;
    this.formControl.controls.manager.setValue(this.newUser.manager);
    this.formControl.controls.client.setValue(this.newUser.client);
    this.formControl.controls.agency.setValue(this.newUser.agency);
  }

  private buildAddress(address: Address) {
    address.city = this.formControl.controls.city.value;
    address.street = this.formControl.controls.street.value;
    address.zipCode = this.formControl.controls.zipCode.value;
  }

  remove(userSkill: UserSkill): void {
    const index = this.userSkills.indexOf(userSkill);
    if (index >= 0) {
      this.userSkills.splice(index, 1);
      this.announcer.announce(`Removed ${userSkill}`);
    }
  }

  openModalAddUserSkill(event: MatAutocompleteSelectedEvent) {
    this.userSkillSelected = new UserSkill();
    this.userSkillSelected.skill = event.option.value;

    console.log(" event.option ====> ", event.option);

    this.skillDialog.open(this.skillModalRef,
      {
        data: this.userSkillSelected
      })

  }

  addSkill() {
    if (this.skillControl.invalid) {
      return;
    }
    if (this.skillControl.controls.rating) {
      let userSkillSelectedFilter = this.userSkills.find((item: any) => this.userSkillSelected.skill?.id == item?.skill?.id);
      let rating: any = this.skillControl.controls.rating.value;
      if (userSkillSelectedFilter) {
        if (userSkillSelectedFilter.rating != rating) {
          userSkillSelectedFilter.rating = rating;
          for (let i = 0; i < this.userSkills.length; i++) {
            if (this.userSkills[i].skill.id == userSkillSelectedFilter.skill.id) {
              this.userSkills[i] = userSkillSelectedFilter;
              break;
            }
          }
        }
        this.skillControl.reset({ rating: '' });
        return;
      }
      this.userSkillSelected.rating = rating;
      this.userSkills.push(this.userSkillSelected);
      this.skillControl.reset({ rating: '' });
      this.clearInput();
      this.skillDialog.closeAll();
    }
  }

  // clear favorie Input
  clearInput() {
    this.skillInput.nativeElement.value = ''; 
    this.formControl.controls.skills.setValue('');
  }





  getPhotoUser() {
    if (this.isEdit && this.newUser.avatar) {
      this.imageData = this.userService.getPhoto(this.newUser.id, this.newUser.avatar);
    } else {
      this.imageData = "assets/images/default-user.jpg"
    }
    this.loadingData = false;
  }

  getManagers() {
    const functions = [FonctionEnum.COMMERCIAL, FonctionEnum.AGENCY_DIRECTOR, FonctionEnum.CTO, FonctionEnum.DIRECTOR, FonctionEnum.ASSISTANT_DIRECTOR];
    // build data
    this.userService.getUsersByFunction(functions)
      .subscribe({
        next: (resp: any) => {
          this.managerList = resp ? resp : [];
        },
        error: (e) => {
        }
      });
  }

  // clientList
  getClients() {
    // build data
    this._clientService.getClients()
      .subscribe({
        next: (resp: any) => {
          this.clientList = resp ? resp : [];
        },
        error: (e) => {
        }
      });
  }


  getListAgency(): void {
    // build data
    this._adminService.getAllAgency()
      .subscribe({
        next: (resp) => {
          this.agencyList = resp ? resp : [];
        },
        error: (e) => {
        }
      });
  }


  getFunctions() {
    const functions =[FonctionEnum.CONSULTANT, FonctionEnum.CTO];
    this.functionService.getFunctionsByCodes(functions)
      .subscribe({
        next: (resp) => {
          this.functions = resp ? resp : [];
        },
        error: (resp) => {
        }
      });
  }


}

