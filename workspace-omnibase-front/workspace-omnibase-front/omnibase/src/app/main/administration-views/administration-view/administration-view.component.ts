import { Component, Inject, OnInit } from '@angular/core';
import { ActivatedRoute } from '@angular/router';
import { EmployeService } from 'src/app/shared/services/employees/employe.service';
import { UserService } from 'src/app/shared/services/user/user.service';

@Component({
    selector: 'app-administration-view',
    templateUrl: './administration-view.component.html',
    styleUrls: ['./administration-view.component.css'],
    standalone: false
})
export class AdministrationViewComponent implements OnInit {

    employeeId: any;
    employeeSelected: any;
    logo: any;

  constructor(private activatedRoute: ActivatedRoute, 
    private employeeService: EmployeService,
    private userService : UserService) { }

  ngOnInit(): void {
    this.employeeId = this.activatedRoute.snapshot.paramMap.get('id')
    this.getClientById(this.employeeId);
  }

  getClientById(employeeId: any) {
    this.employeeService.getById(employeeId).subscribe(result => {
      this.employeeSelected = result;
      this.logo = this.getLogo(employeeId,this.employeeSelected?.image)
    })
  }

  getLogo(employeeId : any , logo: String){
    if(logo){
      return this.userService.getPhoto(employeeId, logo);
    }
    return "assets/images/default-user.jpg"
  }

}

