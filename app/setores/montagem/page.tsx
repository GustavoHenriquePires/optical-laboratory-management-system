import { SectorWorkspace } from "@/components/workspaces/sector-workspace";

export default function MontagemPage() {
  return <SectorWorkspace
    eyebrow="Produção e conferência"
    title="Montagem"
    description="Espaço de trabalho para receber lentes processadas, conferir medidas e executar a montagem conforme a prescrição e as especificações da OS."
    purpose="Reduzir divergências entre a especificação técnica, a montagem realizada e a conferência final."
    primaryHref="/pedidos"
    primaryLabel="Consultar ordens de serviço"
    responsibilities={["Receber OS encaminhadas pela surfaçagem", "Conferir DNP, altura, aro e demais medidas", "Registrar inconformidades e necessidade de retrabalho", "Concluir a montagem e encaminhar para expedição"]}
  />;
}
