import { TestBed } from '@angular/core/testing';

import { AuthorApi } from './author-api';

describe('AuthorApi', () => {
  let service: AuthorApi;

  beforeEach(() => {
    TestBed.configureTestingModule({});
    service = TestBed.inject(AuthorApi);
  });

  it('should be created', () => {
    expect(service).toBeTruthy();
  });
});
