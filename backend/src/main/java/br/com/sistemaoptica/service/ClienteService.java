package br.com.sistemaoptica.service;

import br.com.sistemaoptica.dto.cliente.ClienteRequest;
import br.com.sistemaoptica.dto.cliente.ClienteResponse;
import br.com.sistemaoptica.dto.common.PaginaResponse;
import br.com.sistemaoptica.entity.Cliente;
import br.com.sistemaoptica.exception.RecursoNaoEncontradoException;
import br.com.sistemaoptica.exception.RegraNegocioException;
import br.com.sistemaoptica.repository.ClienteRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.Locale;

@Service
public class ClienteService {
    private final ClienteRepository clienteRepository;
    public ClienteService(ClienteRepository clienteRepository) { this.clienteRepository = clienteRepository; }

    @Transactional(readOnly = true)
    public PaginaResponse<ClienteResponse> listar(String nome, Pageable pageable) {
        Page<Cliente> clientes = nome == null || nome.isBlank() ? clienteRepository.findAll(pageable)
                : clienteRepository.findByRazaoSocialContainingIgnoreCaseOrNomeFantasiaContainingIgnoreCase(nome.strip(), nome.strip(), pageable);
        return PaginaResponse.from(clientes.map(this::toResponse));
    }
    @Transactional(readOnly = true) public ClienteResponse buscarPorId(Long id) { return toResponse(buscarEntidade(id)); }
    @Transactional public ClienteResponse criar(ClienteRequest request) {
        String cnpj = somenteDigitos(request.cnpj()); validarCnpjDisponivel(cnpj, null);
        Cliente cliente = new Cliente(); aplicarDados(cliente, request, cnpj);
        return toResponse(clienteRepository.save(cliente));
    }
    @Transactional public ClienteResponse atualizar(Long id, ClienteRequest request) {
        Cliente cliente = buscarEntidade(id); String cnpj = somenteDigitos(request.cnpj());
        validarCnpjDisponivel(cnpj, id); aplicarDados(cliente, request, cnpj);
        return toResponse(clienteRepository.save(cliente));
    }
    @Transactional public void excluir(Long id) { clienteRepository.delete(buscarEntidade(id)); }
    public Cliente buscarEntidade(Long id) {
        return clienteRepository.findById(id).orElseThrow(() -> new RecursoNaoEncontradoException("Cliente não encontrado com o ID " + id));
    }
    private void validarCnpjDisponivel(String cnpj, Long id) {
        boolean emUso = id == null ? clienteRepository.existsByCnpj(cnpj) : clienteRepository.existsByCnpjAndIdNot(cnpj, id);
        if (emUso) throw new RegraNegocioException("Já existe uma empresa cadastrada com este CNPJ");
    }
    private void aplicarDados(Cliente c, ClienteRequest r, String cnpj) {
        c.setRazaoSocial(normalizar(r.razaoSocial())); c.setNomeFantasia(normalizarOpcional(r.nomeFantasia()));
        c.setCnpj(cnpj);
        String uf = r.uf().strip().toUpperCase(Locale.ROOT);
        String inscricao = normalizarInscricao(r.inscricaoEstadual());
        validarInscricaoEstadual(uf, inscricao);
        c.setInscricaoEstadual(inscricao);
        c.setUf(uf); c.setTelefone(somenteDigitos(r.telefone()));
        c.setEmail(normalizarEmail(r.email())); c.setCondicaoFechamento(r.condicaoFechamento());
    }
    private void validarInscricaoEstadual(String uf, String inscricao) {
        if (inscricao == null) return;
        if ("MS".equals(uf)) {
            if (inscricao.length() != 9 || !(inscricao.startsWith("28") || inscricao.startsWith("50"))) throw new RegraNegocioException("A IE de MS deve conter 9 dígitos e iniciar com 28 ou 50");
            int[] pesos = {9, 8, 7, 6, 5, 4, 3, 2};
            int soma = 0;
            for (int i = 0; i < 8; i++) soma += Character.getNumericValue(inscricao.charAt(i)) * pesos[i];
            int resto = soma % 11;
            int calculado = resto == 0 ? 0 : 11 - resto;
            int digito = calculado > 9 ? 0 : calculado;
            if (digito != Character.getNumericValue(inscricao.charAt(8))) {
                throw new RegraNegocioException("A inscrição estadual de MS informada é inválida");
            }
        }
    }
    private String normalizar(String v) { return v.strip().replaceAll("\\s+", " "); }
    private String normalizarOpcional(String v) { return v == null || v.isBlank() ? null : normalizar(v); }
    private String normalizarInscricao(String v) { return v == null || v.isBlank() ? null : somenteDigitos(v); }
    private String normalizarEmail(String v) { return v == null || v.isBlank() ? null : v.strip().toLowerCase(Locale.ROOT); }
    private String somenteDigitos(String v) { return v.replaceAll("\\D", ""); }
    private ClienteResponse toResponse(Cliente c) {
        return new ClienteResponse(c.getId(), c.getRazaoSocial(), c.getNomeFantasia(), c.getCnpj(), c.getInscricaoEstadual(),
                c.getUf(), c.getTelefone(), c.getEmail(), c.getCondicaoFechamento(), c.getDataCadastro());
    }
}
