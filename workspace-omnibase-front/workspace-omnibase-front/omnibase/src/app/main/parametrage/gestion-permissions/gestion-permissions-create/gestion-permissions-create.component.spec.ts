import { ComponentFixture, TestBed } from '@angular/core/testing';

import { GestionPermissionsCreateComponent } from './gestion-permissions-create.component';

describe('GestionPermissionsCreateComponent', () => {
  let component: GestionPermissionsCreateComponent;
  let fixture: ComponentFixture<GestionPermissionsCreateComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ GestionPermissionsCreateComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(GestionPermissionsCreateComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});

