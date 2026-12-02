import { inject, Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Author, AuthorRequest } from './author';
import { environment } from '../environments/environment';

@Injectable({
  providedIn: 'root',
})
export class AuthorApi {

  private readonly http = inject(HttpClient);

  findAll():Observable<Author[]>{
    return this.http.get<Author[]>(`${environment.apiUrl}/authors`);
  }

  create(request: AuthorRequest):Observable<Author>{
    return this.http.post<Author>(`${environment.apiUrl}/authors`, request);
  }
  rename(id:number, request:AuthorRequest){
    return this.http.put<void>(`${environment.apiUrl}/authors/${id}`, request);
  }
  delete(id: number):Observable<void>{
    return this.http.delete<void>(`${environment.apiUrl}/authors/${id}`);
  }
}
