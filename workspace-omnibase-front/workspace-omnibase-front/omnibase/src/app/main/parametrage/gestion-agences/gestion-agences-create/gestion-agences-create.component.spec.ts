import { ComponentFixture, TestBed } from '@angular/core/testing';

import { GestionAgencesCreateComponent } from './gestion-agences-create.component';

describe('GestionAgencesCreateComponent', () => {
  let component: GestionAgencesCreateComponent;
  let fixture: ComponentFixture<GestionAgencesCreateComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ GestionAgencesCreateComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(GestionAgencesCreateComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});

