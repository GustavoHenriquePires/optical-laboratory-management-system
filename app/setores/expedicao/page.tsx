import { SectorWorkspace } from "@/components/workspaces/sector-workspace";

export default function ExpedicaoPage() {
  return <SectorWorkspace
    eyebrow="Conferência e saída"
    title="Expedição"
    description="Ambiente para conferência final, organização por romaneio e registro da saída das ordens de serviço."
    purpose="Garantir que cada pedido seja conferido, separado e entregue ao destino correto, com histórico de movimentação."
    primaryHref="/pedidos"
    primaryLabel="Consultar ordens de serviço"
    responsibilities={["Receber OS concluídas pela montagem", "Conferir conteúdo e identificação das caixas", "Organizar pedidos em romaneios", "Registrar saída, data, responsável e destino"]}
  />;
}
