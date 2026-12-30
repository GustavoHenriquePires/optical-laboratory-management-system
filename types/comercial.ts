export type TipoRegraComercial = "PRECO_FIXO" | "DESCONTO_PERCENTUAL";
export interface RegraComercial { id:number; servicoId:number; servico:string; tipo:TipoRegraComercial; valor:number; }
export interface TabelaComercial { id:number; nome:string; vigenciaInicio:string; vigenciaFim:string|null; ativo:boolean; regras:RegraComercial[]; }
export interface TabelaComercialRequest { nome:string; vigenciaInicio:string; vigenciaFim:string|null; ativo:boolean; regras:Array<{servicoId:number;tipo:TipoRegraComercial;valor:number}>; }
