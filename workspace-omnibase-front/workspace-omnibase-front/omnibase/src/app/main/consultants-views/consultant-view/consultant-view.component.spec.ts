import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ConsultantsListViewComponent } from './clients-list-view.component';

describe('ClientsListViewComponent', () => {
  let component: ConsultantsListViewComponent;
  let fixture: ComponentFixture<ConsultantsListViewComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ ConsultantsListViewComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(ConsultantsListViewComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});

