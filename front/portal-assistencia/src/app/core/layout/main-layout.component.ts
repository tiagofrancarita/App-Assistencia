import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { RouterModule, RouterOutlet } from '@angular/router';
import { MatSidenavModule } from '@angular/material/sidenav';
import { MatToolbarModule } from '@angular/material/toolbar';
import { MatIconModule } from '@angular/material/icon';
import { TokenStorageService } from '../auth/token-storage.service';

@Component({
  standalone: true,
  selector: 'app-main-layout',
  imports: [
    CommonModule,
    RouterModule,
    RouterOutlet,
    MatSidenavModule,
    MatToolbarModule,
    MatIconModule
  ],
  templateUrl: './main-layout.component.html',
  styleUrl: './main-layout.component.scss'
})
export class MainLayoutComponent implements OnInit {

  usuario = 'Usuário';
  dataAtual = '';
  saudacao = '';

  constructor(private tokenStorage: TokenStorageService) {}

  ngOnInit(): void {
    this.usuario = this.tokenStorage.getUsernameFromToken() ?? 'Usuário';

    this.atualizarDataESaudacao();

    // Atualiza a cada minuto
    setInterval(() => this.atualizarDataESaudacao(), 60000);
  }



  private atualizarDataESaudacao(): void {
    const agora = new Date();
    const hora = agora.getHours();

    // 🔹 SAUDAÇÃO CORRETA
    if (hora >= 5 && hora < 12) {
      this.saudacao = 'Bom dia';
    } else if (hora >= 12 && hora < 18) {
      this.saudacao = 'Boa tarde';
    } else {
      this.saudacao = 'Boa noite';
    }

    // 🔹 DATA FORMATADA
    this.dataAtual = agora.toLocaleString('pt-BR', {
      weekday: 'long',
      day: '2-digit',
      month: 'long',
      year: 'numeric',
      hour: '2-digit',
      minute: '2-digit'
    });
  }
}
