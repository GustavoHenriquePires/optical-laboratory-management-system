import { SectorWorkspace } from "@/components/workspaces/sector-workspace";

export default function FinanceiroSetorPage() {
  return <SectorWorkspace
    eyebrow="Gestão financeira"
    title="Financeiro"
    description="Ambiente para acompanhar condições comerciais, faturamento e recebimentos vinculados aos clientes e às ordens de serviço."
    purpose="Manter a visão financeira por empresa e conectar os valores praticados aos romaneios e relatórios."
    primaryHref="/financeiro"
    primaryLabel="Abrir módulo financeiro"
    responsibilities={["Consultar condições de fechamento por cliente", "Acompanhar faturamento e recebimentos", "Conferir valores de romaneios", "Consultar relatórios financeiros individuais por empresa"]}
  />;
}
