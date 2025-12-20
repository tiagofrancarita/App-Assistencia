import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { Produto } from './produto.model';


@Injectable({ providedIn: 'root' })
export class ProdutoService {


private apiUrl = 'http://localhost:8089/produtos-service';

constructor(private http: HttpClient) {}

cadastrarProduto(produto: Produto): Observable<any> {
    return this.http.post(
      `${this.apiUrl}/produtos/cadastrarProduto`,
      produto
    );
  }

    listar(): Observable<any[]> {
    return this.http.get<any[]>(`${this.apiUrl}/produtos/listarTodos`);
  }


}