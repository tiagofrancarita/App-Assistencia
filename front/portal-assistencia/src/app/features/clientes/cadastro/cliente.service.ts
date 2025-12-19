import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';

@Injectable({ providedIn: 'root' })
export class ClienteService {

  private baseUrl = 'http://localhost:8088/clientes-service';

  constructor(private http: HttpClient) {}

  cadastrarCliente(payload: any): Observable<any> {
    return this.http.post(
      `${this.baseUrl}/clientes/cadastraCliente`,
      payload
    );
  }

  buscarCep(cep: string): Observable<any> {
    return this.http.get(
      `${this.baseUrl}/ceps/buscarCep/${cep}`
    );
  }
}
