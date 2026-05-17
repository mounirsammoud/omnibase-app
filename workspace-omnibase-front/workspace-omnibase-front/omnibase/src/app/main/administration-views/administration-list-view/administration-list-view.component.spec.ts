import { ComponentFixture, TestBed } from '@angular/core/testing';

import { AdministrationListViewComponent } from './administration-list-view.component';

describe('AdministrationListViewComponent', () => {
  let component: AdministrationListViewComponent;
  let fixture: ComponentFixture<AdministrationListViewComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ AdministrationListViewComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(AdministrationListViewComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});

