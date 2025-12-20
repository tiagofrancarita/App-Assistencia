import { Component, OnInit } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { MatSnackBar, MatSnackBarModule } from '@angular/material/snack-bar';
import { MatCardModule } from '@angular/material/card';
import { MatFormFieldModule } from '@angular/material/form-field';
import { MatInputModule } from '@angular/material/input';
import { MatSelectModule } from '@angular/material/select';
import { MatButtonModule } from '@angular/material/button';
import { ProdutoService } from '../../produtos/cadastro/produto.service';
import { ServicoService } from './servico.service';


@Component({
  standalone: true,
  selector: 'app-cadastro-servico',
  imports: [
    CommonModule,
    FormsModule,
    MatSnackBarModule,
    MatCardModule,
    MatFormFieldModule,
    MatInputModule,
    MatSelectModule,
    MatButtonModule
  ],
  templateUrl: './servico.component.html',
  styleUrl: './servico.component.scss'
})
export class CadastroServicoComponent implements OnInit {

  categorias = ['NOTEBOOK', 'CELULAR', 'TABLET', 'IPAD'];
  complexidades = ['BAIXO', 'MEDIO', 'ALTO'];

  produtos: any[] = [];

  servico: any = {
    nome: '',
    descricao: '',
    categoria: '',
    tempoEstimado: null,
    valorMaodeObra: null,
    nivelComplexidade: '',
    pecasEnvolvidas: [],
    garantia: null,
    codigoServico: '',
    prazoAtendimento: null
  };

  constructor(
    private servicoService: ServicoService,
    private produtoService: ProdutoService,
    private snackBar: MatSnackBar
  ) {}

  ngOnInit(): void {
    this.produtoService.listar().subscribe({
      next: produtos => this.produtos = produtos,
      error: () => this.toast('Erro ao carregar produtos', 'error')
    });
  }

  salvar() {
     console.log(JSON.stringify(this.servico, null, 2));
    this.servicoService.cadastrar(this.servico).subscribe({
      next: () => this.toast('Serviço cadastrado com sucesso', 'success'),
      error: err => this.toast(err?.error?.message || 'Erro ao cadastrar serviço', 'error')
    });
  }

  private toast(msg: string, type: 'success' | 'error') {
    this.snackBar.open(msg, 'Fechar', {
      duration: 4000,
      horizontalPosition: 'right',
      verticalPosition: 'top',
      panelClass: ['toast', type === 'success' ? 'toast-success' : 'toast-error']
    });
  }
}
