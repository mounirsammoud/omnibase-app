import { TestBed } from '@angular/core/testing';

import { AdminFormGroupMapperService } from './admin-mapper.service';

describe('AdminFormGroupMapperService', () => {
  let service: AdminFormGroupMapperService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(AdminFormGroupMapperService);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});

