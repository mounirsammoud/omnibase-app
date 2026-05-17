import { ComponentFixture, TestBed } from '@angular/core/testing';
import { AdministrationDeleteViewComponent } from './administration-delete-view.component';


describe('AdministrationDeleteViewComponent', () => {
  let component: AdministrationDeleteViewComponent;
  let fixture: ComponentFixture<AdministrationDeleteViewComponent>;

  beforeEach(async () => {
    await TestBed.configureTestingModule({
      declarations: [ AdministrationDeleteViewComponent ]
    })
    .compileComponents();

    fixture = TestBed.createComponent(AdministrationDeleteViewComponent);
    component = fixture.componentInstance;
    fixture.detectChanges();
  });

  it('should create', () => {
    expect(component).toBeTruthy();
  });
});

