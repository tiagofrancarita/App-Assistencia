import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({ providedIn: 'root' })
export class ServicoService {

  private apiUrl = 'http://localhost:8090/servicos-service/servicos';

  constructor(private http: HttpClient) {}

  cadastrar(servico: any): Observable<any> {
    
    return this.http.post(`${this.apiUrl}/cadastrarServico`, servico);
  }
}
