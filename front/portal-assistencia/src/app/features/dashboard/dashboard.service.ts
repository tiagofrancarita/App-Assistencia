import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';

export interface DashboardMetricas {
  abertas: number;
  emAndamento: number;
  concluidas: number;
  canceladas: number;
}

@Injectable()
export class DashboardService {

  private readonly API =
    'http://localhost:8091/ordem-servico-service/dashboard';

  constructor(private http: HttpClient) {}

  buscarMetricas(): Observable<DashboardMetricas> {
    return this.http.get<DashboardMetricas>(`${this.API}/metricas`);
  }
}
