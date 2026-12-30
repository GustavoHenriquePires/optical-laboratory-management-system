import { apiRequest, queryString } from "@/services/api";
import type { LancamentoFinanceiro,NaturezaLancamento,ResumoFinanceiro } from "@/types/financeiro";
export const listarLancamentos=(natureza?:NaturezaLancamento)=>apiRequest<LancamentoFinanceiro[]>(`/financeiro/lancamentos${queryString({natureza})}`);
export const criarLancamento=(data:{natureza:NaturezaLancamento;descricao:string;clienteId?:number;pedidoId?:number;valor:number;vencimento:string})=>apiRequest<LancamentoFinanceiro>("/financeiro/lancamentos",{method:"POST",body:JSON.stringify(data)});
export const liquidarLancamento=(id:number,data:{valor:number;dataMovimento:string;forma:string;chaveIdempotencia:string})=>apiRequest<LancamentoFinanceiro>(`/financeiro/lancamentos/${id}/liquidacoes`,{method:"POST",body:JSON.stringify(data)});
export const obterResumoFinanceiro=(inicio:string,fim:string)=>apiRequest<ResumoFinanceiro>(`/financeiro/resumo${queryString({inicio,fim})}`);
