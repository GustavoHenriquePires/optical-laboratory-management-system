package br.com.sistemaoptica.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity @Table(name="lancamentos_financeiros")
public class LancamentoFinanceiro {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @Enumerated(EnumType.STRING) @Column(nullable=false,length=10) private NaturezaLancamento natureza;
 @Column(nullable=false,length=180) private String descricao;
 @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="cliente_id") private Cliente cliente;
 @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="pedido_id") private Pedido pedido;
 @Column(nullable=false,precision=12,scale=2) private BigDecimal valor;
 @Column(nullable=false,precision=12,scale=2) private BigDecimal valorLiquidado=BigDecimal.ZERO;
 @Column(nullable=false) private LocalDate vencimento;
 @Enumerated(EnumType.STRING) @Column(nullable=false,length=12) private StatusLancamento status=StatusLancamento.ABERTO;
 @Column(nullable=false,updatable=false) private LocalDateTime criadoEm;
 @OneToMany(mappedBy="lancamento",cascade=CascadeType.ALL,orphanRemoval=true) private List<MovimentacaoFinanceira> movimentacoes=new ArrayList<>();
 @PrePersist void criarData(){if(criadoEm==null)criadoEm=LocalDateTime.now();if(valorLiquidado==null)valorLiquidado=BigDecimal.ZERO;if(status==null)status=StatusLancamento.ABERTO;}
 public Long getId(){return id;} public NaturezaLancamento getNatureza(){return natureza;} public void setNatureza(NaturezaLancamento v){natureza=v;}
 public String getDescricao(){return descricao;} public void setDescricao(String v){descricao=v;} public Cliente getCliente(){return cliente;} public void setCliente(Cliente v){cliente=v;}
 public Pedido getPedido(){return pedido;} public void setPedido(Pedido v){pedido=v;} public BigDecimal getValor(){return valor;} public void setValor(BigDecimal v){valor=v;}
 public BigDecimal getValorLiquidado(){return valorLiquidado;} public void setValorLiquidado(BigDecimal v){valorLiquidado=v;} public LocalDate getVencimento(){return vencimento;} public void setVencimento(LocalDate v){vencimento=v;}
 public StatusLancamento getStatus(){return status;} public void setStatus(StatusLancamento v){status=v;} public LocalDateTime getCriadoEm(){return criadoEm;}
 public List<MovimentacaoFinanceira> getMovimentacoes(){return movimentacoes;}
}
