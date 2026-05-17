import { ComponentFixture, TestBed } from '@angular/core/testing';

import { GestionUserCreateComponent } from './gestion-user-create.component';

describe('GestionUserCreateComponent', () => {
  let component: GestionUserCreateComponent;
  let fixture: ComponentFixture<GestionUserCreateComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ GestionUserCreateComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(GestionUserCreateComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});

