import { ApiClientError } from "@/services/api";
import type { PaginaResponse } from "@/types/api";
import type { Cliente, ClienteListagemParams, ClienteRequest } from "@/types/cliente";

const STORAGE_KEY = "easy-lab:clientes-empresas:v2";
const seed: Cliente[] = [
  { id: 1, razaoSocial: "Ótica Central Comércio Ltda.", nomeFantasia: "Ótica Central", cnpj: "11222333000181", inscricaoEstadual: null, uf: "MS", telefone: "67999881122", email: "contato@oticacentral.com.br", condicaoFechamento: "MENSAL", dataCadastro: "2026-12-01T13:30:00" },
  { id: 2, razaoSocial: "Laboratório Visão Clara Ltda.", nomeFantasia: "Visão Clara", cnpj: "33000167000101", inscricaoEstadual: null, uf: "MS", telefone: "67991234567", email: "financeiro@visaoclara.com.br", condicaoFechamento: "QUINZENAL", dataCadastro: "2026-11-28T10:15:00" },
];
export interface DemoStorage { getItem(key: string): string | null; setItem(key: string, value: string): void; removeItem(key: string): void; }
const digits = (value: string) => value.replace(/\\D/g, "");
function normalize(request: ClienteRequest): ClienteRequest {
  return { ...request, razaoSocial: request.razaoSocial.trim(), nomeFantasia: request.nomeFantasia.trim(),
    cnpj: digits(request.cnpj), inscricaoEstadual: digits(request.inscricaoEstadual), uf: request.uf.toUpperCase(),
    telefone: digits(request.telefone), email: request.email.trim() };
}
export function createDemoClientesService(storage: DemoStorage, latencyMs = 220) {
  const delay = () => latencyMs > 0 ? new Promise<void>(resolve => globalThis.setTimeout(resolve, latencyMs)) : Promise.resolve();
  function read(): Cliente[] {
    const stored = storage.getItem(STORAGE_KEY);
    if (!stored) { const initial = seed.map(x => ({ ...x })); storage.setItem(STORAGE_KEY, JSON.stringify(initial)); return initial; }
    try { const parsed = JSON.parse(stored) as Cliente[]; return Array.isArray(parsed) ? parsed : []; }
    catch { storage.removeItem(STORAGE_KEY); return []; }
  }
  const write = (items: Cliente[]) => storage.setItem(STORAGE_KEY, JSON.stringify(items));
  async function listar(params: ClienteListagemParams = {}): Promise<PaginaResponse<Cliente>> {
    await delay(); const page = Math.max(0, params.page ?? 0); const size = Math.max(1, params.size ?? 10);
    const term = params.nome?.trim().toLocaleLowerCase("pt-BR") ?? "";
    const all = read().filter(c => (c.razaoSocial + " " + (c.nomeFantasia ?? "")).toLocaleLowerCase("pt-BR").includes(term))
      .sort((a,b) => a.razaoSocial.localeCompare(b.razaoSocial, "pt-BR"));
    const totalElements = all.length, totalPages = totalElements ? Math.ceil(totalElements / size) : 0;
    return { content: all.slice(page * size, page * size + size), page, size, totalElements, totalPages, first: page === 0, last: totalPages === 0 || page >= totalPages - 1 };
  }
  async function buscar(id: number): Promise<Cliente> { await delay(); const item = read().find(x => x.id === id); if (!item) throw new ApiClientError("Empresa não encontrada.",404); return item; }
  async function criar(request: ClienteRequest): Promise<Cliente> {
    await delay(); const data = normalize(request), items = read();
    if (items.some(x => x.cnpj === data.cnpj)) throw new ApiClientError("Já existe uma empresa cadastrada com este CNPJ.",409,{cnpj:"CNPJ já cadastrado."});
    const created: Cliente = { ...data, id: items.reduce((m,x)=>Math.max(m,x.id),0)+1, inscricaoEstadual: data.inscricaoEstadual || null, email: data.email || null, dataCadastro: new Date().toISOString() };
    write([...items,created]); return created;
  }
  async function atualizar(id: number, request: ClienteRequest): Promise<Cliente> {
    await delay(); const data = normalize(request), items = read(), index = items.findIndex(x=>x.id===id);
    if (index < 0) throw new ApiClientError("Empresa não encontrada.",404);
    if (items.some(x=>x.id!==id && x.cnpj===data.cnpj)) throw new ApiClientError("Já existe uma empresa cadastrada com este CNPJ.",409,{cnpj:"CNPJ já cadastrado."});
    const updated: Cliente = { ...items[index], ...data, inscricaoEstadual: data.inscricaoEstadual || null, email: data.email || null };
    items[index]=updated; write(items); return updated;
  }
  async function excluir(id:number):Promise<void>{await delay();const items=read();if(!items.some(x=>x.id===id))throw new ApiClientError("Empresa não encontrada.",404);write(items.filter(x=>x.id!==id));}
  async function resetar():Promise<void>{await delay();storage.removeItem(STORAGE_KEY);write(seed.map(x=>({...x})));}
  return { listar, buscar, criar, atualizar, excluir, resetar };
}
function browserDemoService(){if(typeof window==="undefined")throw new ApiClientError("O modo demonstração precisa ser executado no navegador.",0);return createDemoClientesService(window.localStorage);}
export const demoClientesService = {
  listar:(params?:ClienteListagemParams)=>browserDemoService().listar(params),
  buscar:(id:number)=>browserDemoService().buscar(id),
  criar:(data:ClienteRequest)=>browserDemoService().criar(data),
  atualizar:(id:number,data:ClienteRequest)=>browserDemoService().atualizar(id,data),
  excluir:(id:number)=>browserDemoService().excluir(id),
  resetar:()=>browserDemoService().resetar(),
};
