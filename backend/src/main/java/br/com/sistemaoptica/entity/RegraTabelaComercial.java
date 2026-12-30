package br.com.sistemaoptica.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "regras_tabela_comercial", uniqueConstraints = @UniqueConstraint(name = "uk_regra_tabela_servico", columnNames = {"tabela_id", "servico_id"}))
public class RegraTabelaComercial {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @ManyToOne(fetch = FetchType.LAZY, optional = false) @JoinColumn(name = "tabela_id", nullable = false) private TabelaComercial tabela;
    @ManyToOne(fetch = FetchType.LAZY, optional = false) @JoinColumn(name = "servico_id", nullable = false) private ServicoLaboratorio servico;
    @Enumerated(EnumType.STRING) @Column(nullable = false, length = 24) private TipoRegraComercial tipo;
    @Column(nullable = false, precision = 12, scale = 2) private BigDecimal valor;
    public Long getId(){return id;} public TabelaComercial getTabela(){return tabela;} public void setTabela(TabelaComercial v){tabela=v;}
    public ServicoLaboratorio getServico(){return servico;} public void setServico(ServicoLaboratorio v){servico=v;}
    public TipoRegraComercial getTipo(){return tipo;} public void setTipo(TipoRegraComercial v){tipo=v;}
    public BigDecimal getValor(){return valor;} public void setValor(BigDecimal v){valor=v;}
}
