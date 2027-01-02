import { SectorWorkspace } from "@/components/workspaces/sector-workspace";

export default function AtendimentoPage() {
  return <SectorWorkspace
    eyebrow="Relacionamento com clientes"
    title="Atendimento"
    description="Visão de acompanhamento das ordens de serviço e das solicitações dos clientes do laboratório."
    purpose="Centralizar a consulta de OS e manter o cliente informado sem interferir nos registros técnicos de produção."
    primaryHref="/pedidos"
    primaryLabel="Acompanhar ordens de serviço"
    responsibilities={["Consultar OS por número e empresa", "Acompanhar a etapa atual de cada pedido", "Registrar solicitações e contatos", "Informar disponibilidade e conclusão ao cliente"]}
  />;
}
