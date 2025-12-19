import { Component } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { Router } from '@angular/router';
import { MatSnackBar, MatSnackBarModule } from '@angular/material/snack-bar';


import { ProdutoService } from './produto.service';
import { Produto, Categoria } from './produto.model';


@Component({
standalone: true,
selector: 'app-cadastro-produto',
imports: [CommonModule, FormsModule, MatSnackBarModule],
templateUrl: './produto.component.html',
styleUrl: './produto.component.scss'
})
export class CadastroProdutoComponent {


categorias = Object.values(Categoria);


produto: Produto = {
nome: '',
categoria: '',
marca: '',
modelo: '',
numeroSerieImei: '',
descricao: '',
valorCompra: null,
quantidadeEstoque: null,
fornecedor: '',
codigoBarras: '',
localizacaoEstoque: ''
};


constructor(
private produtoService: ProdutoService,
private router: Router,
private snackBar: MatSnackBar
) {}


private showToast(mensagem: string, tipo: 'success' | 'error') {
this.snackBar.open(mensagem, 'Fechar', {
duration: 4000,
horizontalPosition: 'right',
verticalPosition: 'top',
panelClass: [
'toast',
'toast-top-right',
tipo === 'success' ? 'toast-success' : 'toast-error'
]
});
}


salvar() {
this.produtoService.cadastrarProduto(this.produto).subscribe({
next: () => {
this.showToast('Produto cadastrado com sucesso', 'success');
setTimeout(() => this.router.navigate(['/produtos']), 1500);
},
error: (err) => {
this.showToast(err?.error?.message || 'Erro ao cadastrar produto', 'error');
}
});
}
}