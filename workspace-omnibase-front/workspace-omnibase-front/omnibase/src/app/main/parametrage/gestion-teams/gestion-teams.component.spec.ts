import { ComponentFixture, TestBed } from '@angular/core/testing';

import { GestionTeamsComponent } from './gestion-teams.component';

describe('GestionEquipesComponent', () => {
  let component: GestionTeamsComponent;
  let fixture: ComponentFixture<GestionTeamsComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ GestionTeamsComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(GestionTeamsComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});

