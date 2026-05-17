import { ComponentFixture, TestBed } from '@angular/core/testing';

import { ClientsCreateViewsComponent } from './clients-create-views.component';

describe('ClientsCreateViewsComponent', () => {
  let component: ClientsCreateViewsComponent;
  let fixture: ComponentFixture<ClientsCreateViewsComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ ClientsCreateViewsComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(ClientsCreateViewsComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});

