import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { tap } from 'rxjs';
import { TokenStorageService } from './token-storage.service';

@Injectable({ providedIn: 'root' })
export class AuthService {

  private API = 'http://localhost:8085/auth/autenticar';

  constructor(
    private http: HttpClient,
    private tokenStorage: TokenStorageService
  ) {}

  login(login: string, senha: string) {
    return this.http.post<any>(`${this.API}/login`, { login, senha })
      .pipe(
        tap(res => {
          this.tokenStorage.saveAccessToken(res.accessToken);
          this.tokenStorage.saveRefreshToken(res.refreshToken);
        })
      );
  }

  logout() {
    this.tokenStorage.clear();
  }

  isAuthenticated(): boolean {
    return !!this.tokenStorage.getAccessToken();
  }
}