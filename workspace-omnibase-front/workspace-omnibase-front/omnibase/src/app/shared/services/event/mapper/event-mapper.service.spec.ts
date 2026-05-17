import { TestBed } from '@angular/core/testing';

import { EventFormGroupMapperService } from './event-mapper.service';

describe('FormGroupMapperService', () => {
  let service: EventFormGroupMapperService;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(EventFormGroupMapperService);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});

