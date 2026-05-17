import { ComponentFixture, TestBed } from '@angular/core/testing';

import { GestionSkillListComponent } from './gestion-skill-list.component';

describe('GestionSkillListComponent', () => {
  let component: GestionSkillListComponent;
  let fixture: ComponentFixture<GestionSkillListComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ GestionSkillListComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(GestionSkillListComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});

