import { ComponentFixture, TestBed } from '@angular/core/testing';

import { GestionSkillCreateComponent } from './gestion-skill-create.component';

describe('GestionSkillCreateComponent', () => {
  let component: GestionSkillCreateComponent;
  let fixture: ComponentFixture<GestionSkillCreateComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ GestionSkillCreateComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(GestionSkillCreateComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});

