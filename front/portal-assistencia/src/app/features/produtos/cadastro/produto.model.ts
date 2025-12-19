export enum Categoria {
NOTEBOOK = 'NOTEBOOK',
CELULAR = 'CELULAR'
}


export interface Produto {
nome: string;
categoria: Categoria | '';
marca: string;
modelo: string;
numeroSerieImei: string;
descricao?: string;
valorCompra: number | null;
quantidadeEstoque: number | null;
fornecedor?: string;
codigoBarras?: string;
localizacaoEstoque?: string;
}