package br.com.sistemaoptica.service;

import br.com.sistemaoptica.dto.financeiro.*;
import br.com.sistemaoptica.entity.*;
import br.com.sistemaoptica.exception.RecursoNaoEncontradoException;
import br.com.sistemaoptica.exception.RegraNegocioException;
import br.com.sistemaoptica.repository.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
public class FinanceiroService {
 private final LancamentoFinanceiroRepository lancamentos; private final MovimentacaoFinanceiraRepository movimentos;
 private final ClienteRepository clientes; private final PedidoRepository pedidos;
 public FinanceiroService(LancamentoFinanceiroRepository l,MovimentacaoFinanceiraRepository m,ClienteRepository c,PedidoRepository p){lancamentos=l;movimentos=m;clientes=c;pedidos=p;}
 @Transactional(readOnly=true) public List<LancamentoFinanceiroResponse> listar(NaturezaLancamento natureza,Long clienteId){
  List<LancamentoFinanceiro> lista=clienteId!=null?lancamentos.findByClienteIdOrderByVencimentoDesc(clienteId):lancamentos.findAll();
  return lista.stream().filter(x->natureza==null||x.getNatureza()==natureza).map(this::response).toList();
 }
 @Transactional public LancamentoFinanceiroResponse criar(LancamentoFinanceiroRequest r){
  LancamentoFinanceiro l=new LancamentoFinanceiro();l.setNatureza(r.natureza());l.setDescricao(r.descricao().strip());l.setValor(r.valor());l.setVencimento(r.vencimento());
  if(r.clienteId()!=null)l.setCliente(clientes.findById(r.clienteId()).orElseThrow(()->new RecursoNaoEncontradoException("Cliente não encontrado: "+r.clienteId())));
  if(r.pedidoId()!=null)l.setPedido(pedidos.findById(r.pedidoId()).orElseThrow(()->new RecursoNaoEncontradoException("OS não encontrada: "+r.pedidoId())));
  return response(lancamentos.save(l));
 }
 @Transactional public LancamentoFinanceiroResponse liquidar(Long id,LiquidacaoFinanceiraRequest r){
  LancamentoFinanceiro l=buscar(id);
  if(l.getStatus()==StatusLancamento.CANCELADO||l.getStatus()==StatusLancamento.QUITADO)throw new RegraNegocioException("Este lançamento não aceita novas liquidações");
  if(r.chaveIdempotencia()!=null&&!r.chaveIdempotencia().isBlank()) {
   var existente=movimentos.findByChaveIdempotencia(r.chaveIdempotencia());
   if(existente.isPresent()) {
    if(!existente.get().getLancamento().getId().equals(id)) throw new RegraNegocioException("A chave de idempotência já foi utilizada em outro lançamento");
    return response(l);
   }
  }
  BigDecimal saldo=l.getValor().subtract(l.getValorLiquidado());
  if(r.valor().compareTo(saldo)>0)throw new RegraNegocioException("O valor informado ultrapassa o saldo em aberto");
  MovimentacaoFinanceira m=new MovimentacaoFinanceira();m.setLancamento(l);m.setValor(r.valor());m.setDataMovimento(r.dataMovimento());m.setForma(r.forma());m.setChaveIdempotencia(r.chaveIdempotencia());movimentos.save(m); l.getMovimentacoes().add(m);
  BigDecimal liquidado=l.getValorLiquidado().add(r.valor());l.setValorLiquidado(liquidado);l.setStatus(liquidado.compareTo(l.getValor())==0?StatusLancamento.QUITADO:StatusLancamento.PARCIAL);
  return response(lancamentos.save(l));
 }
 @Transactional(readOnly=true) public ResumoFinanceiroResponse resumo(LocalDate inicio,LocalDate fim){
  if(inicio==null||fim==null||fim.isBefore(inicio))throw new RegraNegocioException("Informe um período válido");
  List<LancamentoFinanceiro> receber=lancamentos.findByNaturezaAndVencimentoBetweenOrderByVencimentoAsc(NaturezaLancamento.RECEBER,inicio,fim);
  List<LancamentoFinanceiro> pagar=lancamentos.findByNaturezaAndVencimentoBetweenOrderByVencimentoAsc(NaturezaLancamento.PAGAR,inicio,fim);
  BigDecimal cr=total(receber,false),cp=total(pagar,false);
  BigDecimal rec=movimentos.findByLancamento_NaturezaAndDataMovimentoBetween(NaturezaLancamento.RECEBER,inicio,fim).stream().map(MovimentacaoFinanceira::getValor).reduce(BigDecimal.ZERO,BigDecimal::add);
  BigDecimal pg=movimentos.findByLancamento_NaturezaAndDataMovimentoBetween(NaturezaLancamento.PAGAR,inicio,fim).stream().map(MovimentacaoFinanceira::getValor).reduce(BigDecimal.ZERO,BigDecimal::add);
  return new ResumoFinanceiroResponse(inicio,fim,cr,rec,cp,pg,cr.subtract(cp));
 }
 private BigDecimal total(List<LancamentoFinanceiro> xs,boolean liquidados){return xs.stream().filter(x->x.getStatus()!=StatusLancamento.CANCELADO).map(x->x.getValor().subtract(x.getValorLiquidado())).reduce(BigDecimal.ZERO,BigDecimal::add);}
 private LancamentoFinanceiro buscar(Long id){return lancamentos.findById(id).orElseThrow(()->new RecursoNaoEncontradoException("Lançamento financeiro não encontrado: "+id));}
 private LancamentoFinanceiroResponse response(LancamentoFinanceiro l){
  List<LancamentoFinanceiroResponse.Movimento> ms=l.getMovimentacoes().stream().map(m->new LancamentoFinanceiroResponse.Movimento(m.getId(),m.getValor(),m.getDataMovimento(),m.getForma())).toList();
  return new LancamentoFinanceiroResponse(l.getId(),l.getNatureza(),l.getDescricao(),l.getCliente()==null?null:l.getCliente().getId(),l.getCliente()==null?null:l.getCliente().getRazaoSocial(),l.getPedido()==null?null:l.getPedido().getId(),l.getValor(),l.getValorLiquidado(),l.getValor().subtract(l.getValorLiquidado()),l.getVencimento(),l.getStatus(),ms);
 }
}
