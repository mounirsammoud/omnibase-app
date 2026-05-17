import { ComponentFixture, TestBed } from '@angular/core/testing';

import { GestionUserPermissionsListComponent } from './gestion-user-permissions-list.component';

describe('GestionUserPermissionsListComponent', () => {
  let component: GestionUserPermissionsListComponent;
  let fixture: ComponentFixture<GestionUserPermissionsListComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ GestionUserPermissionsListComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(GestionUserPermissionsListComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});

