import { ComponentFixture, TestBed } from '@angular/core/testing';

import { GestionFonctionsListComponent } from './gestion-fonctions-list.component';

describe('GestionFonctionsListComponent', () => {
  let component: GestionFonctionsListComponent;
  let fixture: ComponentFixture<GestionFonctionsListComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ GestionFonctionsListComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(GestionFonctionsListComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});

