import { apiRequest } from "@/services/api";
import type { TabelaComercial, TabelaComercialRequest } from "@/types/comercial";
export const listarTabelasComerciais=()=>apiRequest<TabelaComercial[]>("/tabelas-comerciais");
export const criarTabelaComercial=(data:TabelaComercialRequest)=>apiRequest<TabelaComercial>("/tabelas-comerciais",{method:"POST",body:JSON.stringify(data)});
export const atualizarTabelaComercial=(id:number,data:TabelaComercialRequest)=>apiRequest<TabelaComercial>(`/tabelas-comerciais/${id}`,{method:"PUT",body:JSON.stringify(data)});
export const associarTabelaCliente=(clienteId:number,tabelaId:number)=>apiRequest<void>(`/clientes/${clienteId}/tabela-comercial/${tabelaId}`,{method:"PUT"});
export const removerTabelaCliente=(clienteId:number)=>apiRequest<void>(`/clientes/${clienteId}/tabela-comercial`,{method:"DELETE"});
