import { ComponentFixture, TestBed } from '@angular/core/testing';

import { GestionUserPermissionsViewComponent } from './gestion-user-permissions-view.component';

describe('GestionUserPermissionsViewComponent', () => {
  let component: GestionUserPermissionsViewComponent;
  let fixture: ComponentFixture<GestionUserPermissionsViewComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ GestionUserPermissionsViewComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(GestionUserPermissionsViewComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});

