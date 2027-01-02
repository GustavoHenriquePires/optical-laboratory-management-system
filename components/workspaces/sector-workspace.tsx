import Link from "next/link";
import {
  ArrowLeft,
  ArrowRight,
  ClipboardList,
  UsersRound,
  Activity,
  ShieldCheck,
} from "lucide-react";

export interface SectorWorkspaceProps {
  title: string;
  eyebrow: string;
  description: string;
  purpose: string;
  responsibilities: string[];
  primaryHref: string;
  primaryLabel: string;
}

export function SectorWorkspace({
  title,
  eyebrow,
  description,
  purpose,
  responsibilities,
  primaryHref,
  primaryLabel,
}: SectorWorkspaceProps) {
  return (
    <div className="mx-auto w-full max-w-[1480px] space-y-6">
      <Link href="/" className="inline-flex items-center gap-2 text-sm font-medium text-slate-500 hover:text-teal-700">
        <ArrowLeft className="size-4" /> Voltar ao painel central
      </Link>

      <section className="overflow-hidden rounded-3xl border border-slate-200 bg-white shadow-sm">
        <div className="border-b border-slate-100 bg-gradient-to-br from-teal-50 via-white to-white px-6 py-8 sm:px-8">
          <p className="text-xs font-bold uppercase tracking-[.18em] text-teal-700">{eyebrow}</p>
          <h2 className="mt-2 text-3xl font-semibold tracking-tight text-slate-950">{title}</h2>
          <p className="mt-3 max-w-3xl text-sm leading-6 text-slate-600">{description}</p>
          <Link href={primaryHref} className="mt-6 inline-flex min-h-11 items-center gap-2 rounded-xl bg-teal-700 px-4 text-sm font-semibold text-white hover:bg-teal-800">
            {primaryLabel} <ArrowRight className="size-4" />
          </Link>
        </div>

        <div className="grid gap-4 p-5 sm:grid-cols-3 sm:p-6">
          <article className="rounded-2xl border border-slate-200 p-4">
            <span className="grid size-10 place-items-center rounded-xl bg-teal-50 text-teal-700"><ClipboardList className="size-5" /></span>
            <h3 className="mt-4 text-sm font-semibold text-slate-900">OS compartilhadas</h3>
            <p className="mt-1 text-xs leading-5 text-slate-500">O setor consulta a mesma ordem de serviço central, sem duplicar cadastro ou dados.</p>
          </article>
          <article className="rounded-2xl border border-slate-200 p-4">
            <span className="grid size-10 place-items-center rounded-xl bg-indigo-50 text-indigo-700"><Activity className="size-5" /></span>
            <h3 className="mt-4 text-sm font-semibold text-slate-900">Fluxo rastreável</h3>
            <p className="mt-1 text-xs leading-5 text-slate-500">As movimentações devem registrar etapa, responsável, data e observações.</p>
          </article>
          <article className="rounded-2xl border border-slate-200 p-4">
            <span className="grid size-10 place-items-center rounded-xl bg-amber-50 text-amber-700"><ShieldCheck className="size-5" /></span>
            <h3 className="mt-4 text-sm font-semibold text-slate-900">Acesso por função</h3>
            <p className="mt-1 text-xs leading-5 text-slate-500">A separação visual prepara os espaços para permissões específicas por setor.</p>
          </article>
        </div>
      </section>

      <section className="grid gap-6 lg:grid-cols-[minmax(0,1.2fr)_minmax(260px,.8fr)]">
        <article className="rounded-2xl border border-slate-200 bg-white p-5 sm:p-6">
          <h3 className="font-semibold text-slate-900">Responsabilidades do setor</h3>
          <p className="mt-1 text-xs text-slate-500">Escopo funcional deste ambiente de trabalho.</p>
          <ul className="mt-5 space-y-3">
            {responsibilities.map((item) => (
              <li key={item} className="flex items-start gap-3 text-sm leading-5 text-slate-700">
                <span className="mt-1.5 size-1.5 shrink-0 rounded-full bg-teal-600" /> {item}
              </li>
            ))}
          </ul>
        </article>
        <article className="rounded-2xl border border-slate-200 bg-slate-950 p-5 text-white sm:p-6">
          <span className="grid size-10 place-items-center rounded-xl bg-white/10 text-teal-300"><UsersRound className="size-5" /></span>
          <h3 className="mt-4 font-semibold">Objetivo operacional</h3>
          <p className="mt-2 text-sm leading-6 text-slate-300">{purpose}</p>
          <div className="mt-6 border-t border-white/10 pt-4">
            <p className="text-[10px] font-bold uppercase tracking-[.16em] text-slate-500">Arquitetura Easy Lab</p>
            <p className="mt-1 text-xs leading-5 text-slate-400">Ambiente próprio por setor, com dados e ordens de serviço centralizados.</p>
          </div>
        </article>
      </section>
    </div>
  );
}
