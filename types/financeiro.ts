export type NaturezaLancamento="RECEBER"|"PAGAR";
export type StatusLancamento="ABERTO"|"PARCIAL"|"QUITADO"|"CANCELADO";
export interface LancamentoFinanceiro { id:number;natureza:NaturezaLancamento;descricao:string;clienteId:number|null;cliente:string|null;pedidoId:number|null;valor:number;valorLiquidado:number;saldo:number;vencimento:string;status:StatusLancamento;movimentacoes:Array<{id:number;valor:number;dataMovimento:string;forma:string|null}>; }
export interface ResumoFinanceiro { inicio:string;fim:string;contasAReceber:number;recebido:number;contasAPagar:number;pago:number;saldoProjetado:number; }
