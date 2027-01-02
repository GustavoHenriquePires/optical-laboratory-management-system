import { SectorWorkspace } from "@/components/workspaces/sector-workspace";

export default function SurfacagemPage() {
  return <SectorWorkspace
    eyebrow="Produção técnica"
    title="Surfaçagem"
    description="Ambiente dedicado às etapas técnicas de fabricação das lentes, conectado às ordens de serviço do laboratório."
    purpose="Organizar a produção técnica e manter os parâmetros utilizados em cada OS disponíveis para conferência e rastreabilidade."
    primaryHref="/pedidos"
    primaryLabel="Consultar ordens de serviço"
    responsibilities={["Receber OS liberadas para produção técnica", "Registrar cálculos e parâmetros de surfaçagem", "Acompanhar produção, tratamentos e retrabalho", "Encaminhar a OS para a próxima etapa com registro da movimentação"]}
  />;
}
