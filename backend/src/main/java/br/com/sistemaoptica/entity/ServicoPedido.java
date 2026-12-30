package br.com.sistemaoptica.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;

@Entity
@Table(name = "servicos_pedido")
public class ServicoPedido {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "pedido_id", nullable = false)
    private Pedido pedido;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "servico_id", nullable = false)
    private ServicoLaboratorio servico;

    @Column(nullable = false)
    private Integer quantidade = 1;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal precoUnitario;

    @Column(nullable = false, precision = 12, scale = 2)
    private BigDecimal subtotal;

    @Column(precision = 12, scale = 2) private BigDecimal precoBase;
    @Enumerated(EnumType.STRING) @Column(length = 24) private TipoRegraComercial tipoRegraComercial;
    @Column(precision = 12, scale = 2) private BigDecimal valorRegraComercial;
    private Long tabelaComercialId;
    @Column(length = 100) private String tabelaComercialNome;

    public Long getId() { return id; }
    public Pedido getPedido() { return pedido; }
    public void setPedido(Pedido pedido) { this.pedido = pedido; }
    public ServicoLaboratorio getServico() { return servico; }
    public void setServico(ServicoLaboratorio servico) { this.servico = servico; }
    public Integer getQuantidade() { return quantidade; }
    public void setQuantidade(Integer quantidade) { this.quantidade = quantidade; }
    public BigDecimal getPrecoUnitario() { return precoUnitario; }
    public void setPrecoUnitario(BigDecimal precoUnitario) { this.precoUnitario = precoUnitario; }
    public BigDecimal getPrecoBase(){return precoBase;} public void setPrecoBase(BigDecimal v){precoBase=v;}
    public TipoRegraComercial getTipoRegraComercial(){return tipoRegraComercial;} public void setTipoRegraComercial(TipoRegraComercial v){tipoRegraComercial=v;}
    public BigDecimal getValorRegraComercial(){return valorRegraComercial;} public void setValorRegraComercial(BigDecimal v){valorRegraComercial=v;}
    public Long getTabelaComercialId(){return tabelaComercialId;} public void setTabelaComercialId(Long v){tabelaComercialId=v;}
    public String getTabelaComercialNome(){return tabelaComercialNome;} public void setTabelaComercialNome(String v){tabelaComercialNome=v;}
    public BigDecimal getSubtotal() { return subtotal; }
    public void setSubtotal(BigDecimal subtotal) { this.subtotal = subtotal; }
}
