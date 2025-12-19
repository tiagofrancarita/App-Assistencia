export interface ClienteDTO {
  nome: string;
  cpfCnpj: string;
  telefone: string;
  email: string;
  dataDeNascimento: string;
  endereco: {
    cep: string;
    rua: string;
    numero: string;
    complemento: string;
    bairro: string;
    cidade: string;
    estado: string;
  };
}
