import { ComponentFixture, TestBed } from '@angular/core/testing';

import { AdministrationCreateViewsComponent } from './administration-create-views.component';

describe('AdministrationCreateViewsComponent', () => {
  let component: AdministrationCreateViewsComponent;
  let fixture: ComponentFixture<AdministrationCreateViewsComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ AdministrationCreateViewsComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(AdministrationCreateViewsComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});

