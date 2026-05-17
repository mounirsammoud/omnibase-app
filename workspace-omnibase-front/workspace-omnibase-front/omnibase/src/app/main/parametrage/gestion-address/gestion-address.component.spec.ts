import { ComponentFixture, TestBed } from '@angular/core/testing';

import { GestionAddressComponent } from './gestion-address.component';

describe('GestionAddressComponent', () => {
  let component: GestionAddressComponent;
  let fixture: ComponentFixture<GestionAddressComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ GestionAddressComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(GestionAddressComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});

