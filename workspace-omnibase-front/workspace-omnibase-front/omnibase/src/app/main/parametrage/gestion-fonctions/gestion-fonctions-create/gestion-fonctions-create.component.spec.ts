import { ComponentFixture, TestBed } from '@angular/core/testing';

import { GestionFonctionsCreateComponent } from './gestion-fonctions-create.component';

describe('GestionFonctionsCreateComponent', () => {
  let component: GestionFonctionsCreateComponent;
  let fixture: ComponentFixture<GestionFonctionsCreateComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ GestionFonctionsCreateComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(GestionFonctionsCreateComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});

