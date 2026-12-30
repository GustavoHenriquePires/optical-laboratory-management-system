export type CondicaoFechamento = "A_VISTA" | "SEMANAL" | "QUINZENAL" | "MENSAL";

export interface Cliente {
  id: number;
  razaoSocial: string;
  nomeFantasia: string | null;
  cnpj: string;
  inscricaoEstadual: string | null;
  uf: string;
  telefone: string;
  email: string | null;
  condicaoFechamento: CondicaoFechamento;
  dataCadastro: string;
}

export interface ClienteRequest {
  razaoSocial: string;
  nomeFantasia: string;
  cnpj: string;
  inscricaoEstadual: string;
  uf: string;
  telefone: string;
  email: string;
  condicaoFechamento: CondicaoFechamento;
}

export interface ClienteListagemParams {
  nome?: string;
  page?: number;
  size?: number;
  sort?: string;
}
