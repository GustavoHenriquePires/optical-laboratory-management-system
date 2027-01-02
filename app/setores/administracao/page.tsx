import { SectorWorkspace } from "@/components/workspaces/sector-workspace";

export default function AdministracaoPage() {
  return <SectorWorkspace
    eyebrow="Gestão do laboratório"
    title="Administração"
    description="Ambiente de gestão geral do Easy Lab, com visão dos setores, usuários, configurações e indicadores operacionais."
    purpose="Coordenar o funcionamento do laboratório e garantir que cada usuário tenha acesso às ferramentas correspondentes à sua função."
    primaryHref="/"
    primaryLabel="Abrir painel central"
    responsibilities={["Acompanhar indicadores gerais do laboratório", "Organizar usuários e funções", "Manter configurações operacionais", "Acompanhar histórico e movimentações entre setores"]}
  />;
}
