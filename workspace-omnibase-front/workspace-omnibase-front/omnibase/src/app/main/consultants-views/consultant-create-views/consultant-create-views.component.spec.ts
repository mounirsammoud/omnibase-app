import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ConsultantCreateViewsComponent } from './consultant-create-views.component';

describe('ConsultantCreateViewsComponent', () => {
  let component: ConsultantCreateViewsComponent;
  let fixture: ComponentFixture<ConsultantCreateViewsComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ ConsultantCreateViewsComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(ConsultantCreateViewsComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});

