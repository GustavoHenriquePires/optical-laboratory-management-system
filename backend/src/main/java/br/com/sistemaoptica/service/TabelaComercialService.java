package br.com.sistemaoptica.service;

import br.com.sistemaoptica.dto.comercial.*;
import br.com.sistemaoptica.entity.*;
import br.com.sistemaoptica.exception.RecursoNaoEncontradoException;
import br.com.sistemaoptica.exception.RegraNegocioException;
import br.com.sistemaoptica.repository.ServicoLaboratorioRepository;
import br.com.sistemaoptica.repository.TabelaComercialRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.math.BigDecimal;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class TabelaComercialService {
    private final TabelaComercialRepository tabelas;
    private final ServicoLaboratorioRepository servicos;
    public TabelaComercialService(TabelaComercialRepository tabelas, ServicoLaboratorioRepository servicos) { this.tabelas=tabelas; this.servicos=servicos; }

    @Transactional(readOnly=true) public List<TabelaComercialResponse> listar() { return tabelas.findAllByOrderByNomeAsc().stream().map(this::response).toList(); }
    @Transactional(readOnly=true) public TabelaComercialResponse buscar(Long id) { return response(entidade(id)); }
    @Transactional public TabelaComercialResponse criar(TabelaComercialRequest request) {
        validarVigencia(request); TabelaComercial tabela=new TabelaComercial(); preencher(tabela,request); return response(tabelas.save(tabela));
    }
    @Transactional public TabelaComercialResponse atualizar(Long id,TabelaComercialRequest request) {
        validarVigencia(request); TabelaComercial tabela=entidade(id); tabela.getRegras().clear(); preencher(tabela,request); return response(tabelas.save(tabela));
    }
    public TabelaComercial entidade(Long id) { return tabelas.findById(id).orElseThrow(()->new RecursoNaoEncontradoException("Tabela comercial não encontrada: "+id)); }
    private void validarVigencia(TabelaComercialRequest r) { if(r.vigenciaFim()!=null && r.vigenciaFim().isBefore(r.vigenciaInicio())) throw new RegraNegocioException("A data final não pode ser anterior à data inicial"); }
    private void preencher(TabelaComercial t,TabelaComercialRequest r) {
        t.setNome(r.nome().strip()); t.setVigenciaInicio(r.vigenciaInicio()); t.setVigenciaFim(r.vigenciaFim()); t.setAtivo(r.ativo()==null || r.ativo());
        Set<Long> ids=new HashSet<>();
        if(r.regras()!=null) for(RegraComercialRequest item:r.regras()) {
            if(!ids.add(item.servicoId())) throw new RegraNegocioException("Um serviço não pode aparecer duas vezes na mesma tabela");
            if(item.tipo()==TipoRegraComercial.DESCONTO_PERCENTUAL && item.valor().compareTo(new BigDecimal("100"))>0) throw new RegraNegocioException("O desconto percentual não pode ultrapassar 100%");
            ServicoLaboratorio servico=servicos.findById(item.servicoId()).orElseThrow(()->new RecursoNaoEncontradoException("Serviço não encontrado: "+item.servicoId()));
            if(!Boolean.TRUE.equals(servico.getAtivo())) throw new RegraNegocioException("Não é possível precificar serviço inativo: "+servico.getDescricao());
            RegraTabelaComercial regra=new RegraTabelaComercial(); regra.setServico(servico); regra.setTipo(item.tipo()); regra.setValor(item.valor()); t.adicionarRegra(regra);
        }
    }
    private TabelaComercialResponse response(TabelaComercial t) {
        List<TabelaComercialResponse.Regra> regras=t.getRegras().stream().map(r->new TabelaComercialResponse.Regra(r.getId(),r.getServico().getId(),r.getServico().getDescricao(),r.getTipo(),r.getValor())).toList();
        return new TabelaComercialResponse(t.getId(),t.getNome(),t.getVigenciaInicio(),t.getVigenciaFim(),t.getAtivo(),regras);
    }
}
