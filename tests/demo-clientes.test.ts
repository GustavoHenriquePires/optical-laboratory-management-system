import { beforeEach, describe, expect, it } from "vitest";
import { createDemoClientesService, type DemoStorage } from "@/services/demo-clientes";

class MemoryStorage implements DemoStorage {
  private readonly values = new Map<string, string>();
  getItem(key: string) { return this.values.get(key) ?? null; }
  setItem(key: string, value: string) { this.values.set(key, value); }
  removeItem(key: string) { this.values.delete(key); }
  clear() { this.values.clear(); }
}
const empresa = {
  razaoSocial: "Empresa Nova Ltda.", nomeFantasia: "Empresa Nova", cnpj: "11.222.333/0001-81",
  inscricaoEstadual: "", uf: "MS", telefone: "(67) 99999-0000", email: "contato@empresa.com",
  condicaoFechamento: "MENSAL" as const,
};

describe("serviço de empresas em modo demonstração", () => {
  const storage = new MemoryStorage();
  const service = createDemoClientesService(storage, 0);
  beforeEach(() => storage.clear());

  it("lista empresas com paginação", async () => {
    const result = await service.listar({ page: 0, size: 10 });
    expect(result.totalElements).toBe(2);
    expect(result.content[0].razaoSocial).toContain("Ótica Central");
  });

  it("pesquisa por razão social e nome fantasia", async () => {
    const result = await service.listar({ nome: "CENTRAL" });
    expect(result.totalElements).toBe(1);
    expect(result.content[0].nomeFantasia).toBe("Ótica Central");
  });

  it("cria e consulta uma empresa", async () => {
    const created = await service.criar(empresa);
    expect(created.id).toBe(3);
    expect(created.razaoSocial).toBe("Empresa Nova Ltda.");
    expect(created.cnpj).toBe("11222333000181");
    await expect(service.buscar(created.id)).resolves.toMatchObject({ condicaoFechamento: "MENSAL" });
  });

  it("edita e exclui uma empresa", async () => {
    const updated = await service.atualizar(1, { ...empresa, razaoSocial: "Ótica Central Atualizada" });
    expect(updated.razaoSocial).toBe("Ótica Central Atualizada");
    await service.excluir(1);
    await expect(service.buscar(1)).rejects.toMatchObject({ status: 404 });
  });

  it("impede CNPJ duplicado e restaura a base", async () => {
    await expect(service.criar({ ...empresa, razaoSocial: "Outra empresa" })).rejects.toMatchObject({
      status: 409, fieldErrors: { cnpj: "CNPJ já cadastrado." },
    });
    await service.excluir(1);
    await service.resetar();
    expect((await service.listar({ size: 10 })).totalElements).toBe(2);
  });
});
