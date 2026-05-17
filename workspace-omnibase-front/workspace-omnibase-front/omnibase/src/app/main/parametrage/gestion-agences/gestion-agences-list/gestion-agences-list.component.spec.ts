import { ComponentFixture, TestBed } from '@angular/core/testing';

import { GestionAgencesListComponent } from './gestion-agences-list.component';

describe('GestionAgencesListComponent', () => {
  let component: GestionAgencesListComponent;
  let fixture: ComponentFixture<GestionAgencesListComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ GestionAgencesListComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(GestionAgencesListComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});

