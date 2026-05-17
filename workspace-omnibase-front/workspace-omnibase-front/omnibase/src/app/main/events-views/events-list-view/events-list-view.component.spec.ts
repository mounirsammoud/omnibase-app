import { ComponentFixture, TestBed } from '@angular/core/testing';

import { EventsListViewComponent } from './events-list-view.component';

describe('EventsListViewComponent', () => {
  let component: EventsListViewComponent;
  let fixture: ComponentFixture<EventsListViewComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ EventsListViewComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(EventsListViewComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});

