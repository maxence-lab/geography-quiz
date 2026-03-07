import { inject, Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Country } from '../models/country.model';

@Injectable({ providedIn: 'root' })
export class CountryService {
  private http = inject(HttpClient);
  private base = '/api/countries';

  getAll(): Observable<Country[]> {
    return this.http.get<Country[]>(this.base);
  }

  getByCode(code: string): Observable<Country> {
    return this.http.get<Country>(`${this.base}/${code}`);
  }

  getByContinent(continent: string): Observable<Country[]> {
    return this.http.get<Country[]>(this.base, { params: { continent } });
  }
}
