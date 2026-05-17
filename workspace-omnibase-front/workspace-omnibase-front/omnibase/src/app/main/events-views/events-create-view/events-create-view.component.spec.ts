import { ComponentFixture, TestBed } from '@angular/core/testing';

import { EventsCreateViewComponent } from './events-create-view.component';

describe('EventsCreateViewComponent', () => {
  let component: EventsCreateViewComponent;
  let fixture: ComponentFixture<EventsCreateViewComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ EventsCreateViewComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(EventsCreateViewComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});

