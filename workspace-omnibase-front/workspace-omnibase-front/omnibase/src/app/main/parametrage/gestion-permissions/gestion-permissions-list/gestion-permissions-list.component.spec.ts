import { ComponentFixture, TestBed } from '@angular/core/testing';

import { GestionPermissionsListComponent } from './gestion-permissions-list.component';

describe('GestionPermissionsComponent', () => {
  let component: GestionPermissionsListComponent;
  let fixture: ComponentFixture<GestionPermissionsListComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ GestionPermissionsListComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(GestionPermissionsListComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});

