import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import { MatSnackBar, MatSnackBarModule } from '@angular/material/snack-bar';
import { ClienteService } from './cliente.service';

@Component({
  standalone: true,
  selector: 'app-cadastro-cliente',
  imports: [
    CommonModule,
    FormsModule,
    MatSnackBarModule
  ],
  templateUrl: './cadastro-cliente.component.html',
  styleUrl: './cadastro-cliente.component.scss'
})
export class CadastroClienteComponent {

  cliente: any = {
    nome: '',
    cpfCnpj: '',
    telefone: '',
    email: '',
    dataDeNascimento: '',
    endereco: {
      cep: '',
      rua: '',
      numero: '',
      complemento: '',
      bairro: '',
      cidade: '',
      estado: ''
    }
  };

  constructor(
    private clienteService: ClienteService,
    private router: Router,
    private snackBar: MatSnackBar
  ) {}

  private showToast(mensagem: string, tipo: 'success' | 'error') {
    this.snackBar.open(mensagem, 'Fechar', {
      duration: 4000,
      horizontalPosition: 'right',
      verticalPosition: 'top',
      panelClass: ['toast', tipo === 'success' ? 'toast-success' : 'toast-error']
    });
  }

  salvar() {
    this.clienteService.cadastrarCliente(this.cliente).subscribe({
      next: () => {
        this.showToast('Cliente cadastrado com sucesso', 'success');
        setTimeout(() => this.router.navigate(['/dashboard']), 1500);
      },
      error: (err) => {
        this.showToast(err?.error?.message || 'Erro ao cadastrar cliente', 'error');
      }
    });
  }
}