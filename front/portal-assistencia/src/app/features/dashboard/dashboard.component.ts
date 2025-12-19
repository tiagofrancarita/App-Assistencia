import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { MatIconModule } from '@angular/material/icon';

import { DashboardService, DashboardMetricas } from './dashboard.service';

@Component({
  selector: 'app-dashboard',
  standalone: true,
  imports: [
    CommonModule,
    MatIconModule
  ],
  providers: [
    DashboardService // 🔥🔥🔥 AQUI ESTÁ A SOLUÇÃO
  ],
  templateUrl: './dashboard.component.html',
  styleUrls: ['./dashboard.component.scss']
})
export class DashboardComponent implements OnInit {

  metricas: DashboardMetricas = {
    abertas: 0,
    emAndamento: 0,
    concluidas: 0,
    canceladas: 0
  };

  constructor(private service: DashboardService) {}

  ngOnInit(): void {
    this.service.buscarMetricas().subscribe({
      next: res => this.metricas = res,
      error: err => console.error('Erro ao carregar métricas', err)
    });
  }
}
