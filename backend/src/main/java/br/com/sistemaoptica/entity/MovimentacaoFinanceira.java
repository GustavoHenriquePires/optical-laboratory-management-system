package br.com.sistemaoptica.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity @Table(name="movimentacoes_financeiras",uniqueConstraints=@UniqueConstraint(name="uk_movimento_idempotencia",columnNames="chave_idempotencia"))
public class MovimentacaoFinanceira {
 @Id @GeneratedValue(strategy=GenerationType.IDENTITY) private Long id;
 @ManyToOne(fetch=FetchType.LAZY,optional=false) @JoinColumn(name="lancamento_id",nullable=false) private LancamentoFinanceiro lancamento;
 @Column(nullable=false,precision=12,scale=2) private BigDecimal valor;
 @Column(nullable=false) private LocalDate dataMovimento;
 @Column(length=80) private String forma;
 @Column(name="chave_idempotencia",length=80) private String chaveIdempotencia;
 @Column(nullable=false,updatable=false) private LocalDateTime criadoEm;
 @PrePersist void criarData(){if(criadoEm==null)criadoEm=LocalDateTime.now();}
 public Long getId(){return id;} public LancamentoFinanceiro getLancamento(){return lancamento;} public void setLancamento(LancamentoFinanceiro v){lancamento=v;}
 public BigDecimal getValor(){return valor;} public void setValor(BigDecimal v){valor=v;} public LocalDate getDataMovimento(){return dataMovimento;} public void setDataMovimento(LocalDate v){dataMovimento=v;}
 public String getForma(){return forma;} public void setForma(String v){forma=v;} public String getChaveIdempotencia(){return chaveIdempotencia;} public void setChaveIdempotencia(String v){chaveIdempotencia=v;}
}
