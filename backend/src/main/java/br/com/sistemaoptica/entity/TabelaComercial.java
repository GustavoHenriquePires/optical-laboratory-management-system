package br.com.sistemaoptica.entity;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "tabelas_comerciais")
public class TabelaComercial {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) private Long id;
    @Column(nullable = false, length = 100) private String nome;
    @Column(nullable = false) private LocalDate vigenciaInicio;
    private LocalDate vigenciaFim;
    @Column(nullable = false) private Boolean ativo = true;
    @OneToMany(mappedBy = "tabela", cascade = CascadeType.ALL, orphanRemoval = true) private List<RegraTabelaComercial> regras = new ArrayList<>();
    public void adicionarRegra(RegraTabelaComercial regra) { regras.add(regra); regra.setTabela(this); }
    public Long getId(){return id;} public String getNome(){return nome;} public void setNome(String v){nome=v;}
    public LocalDate getVigenciaInicio(){return vigenciaInicio;} public void setVigenciaInicio(LocalDate v){vigenciaInicio=v;}
    public LocalDate getVigenciaFim(){return vigenciaFim;} public void setVigenciaFim(LocalDate v){vigenciaFim=v;}
    public Boolean getAtivo(){return ativo;} public void setAtivo(Boolean v){ativo=v;}
    public List<RegraTabelaComercial> getRegras(){return regras;}
}
