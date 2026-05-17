import { ComponentFixture, TestBed } from '@angular/core/testing';

import { UserEventsViewComponent } from './user-events-view.component';

describe('UserEventsViewComponent', () => {
  let component: UserEventsViewComponent;
  let fixture: ComponentFixture<UserEventsViewComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ UserEventsViewComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(UserEventsViewComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});

