package br.com.sistemaoptica.service;

import br.com.sistemaoptica.dto.cliente.ClienteRequest;
import br.com.sistemaoptica.dto.cliente.ClienteResponse;
import br.com.sistemaoptica.entity.Cliente;
import br.com.sistemaoptica.entity.CondicaoFechamento;
import br.com.sistemaoptica.exception.RecursoNaoEncontradoException;
import br.com.sistemaoptica.exception.RegraNegocioException;
import br.com.sistemaoptica.repository.ClienteRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.time.LocalDateTime;
import java.util.Optional;
import static org.assertj.core.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ClienteServiceTest {
    @Mock private ClienteRepository clienteRepository;
    private ClienteService clienteService;
    @BeforeEach void setUp() { clienteService = new ClienteService(clienteRepository); }

    @Test void deveCriarEmpresaComDadosNormalizados() {
        ClienteRequest request = new ClienteRequest("  Empresa   Exemplo Ltda. ", "Exemplo",
                "11.222.333/0001-81", "281234566", "MS", "(67) 99999-9999",
                "  FINANCEIRO@EXEMPLO.COM ", CondicaoFechamento.QUINZENAL);
        when(clienteRepository.existsByCnpj("11222333000181")).thenReturn(false);
        when(clienteRepository.save(any(Cliente.class))).thenAnswer(invocation -> {
            Cliente c = invocation.getArgument(0); c.setId(1L);
            c.setDataCadastro(LocalDateTime.of(2026, 12, 29, 10, 0)); return c;
        });
        ClienteResponse response = clienteService.criar(request);
        assertThat(response.razaoSocial()).isEqualTo("Empresa Exemplo Ltda.");
        assertThat(response.cnpj()).isEqualTo("11222333000181");
        assertThat(response.inscricaoEstadual()).isEqualTo("281234566");
        assertThat(response.condicaoFechamento()).isEqualTo(CondicaoFechamento.QUINZENAL);
        assertThat(response.email()).isEqualTo("financeiro@exemplo.com");
    }

    @Test void naoDeveCriarEmpresaQuandoCnpjJaExiste() {
        ClienteRequest request = new ClienteRequest("Empresa Exemplo", "", "11222333000181", "", "MS",
                "67999999999", "", CondicaoFechamento.MENSAL);
        when(clienteRepository.existsByCnpj("11222333000181")).thenReturn(true);
        assertThatThrownBy(() -> clienteService.criar(request)).isInstanceOf(RegraNegocioException.class)
                .hasMessage("Já existe uma empresa cadastrada com este CNPJ");
        verify(clienteRepository, never()).save(any(Cliente.class));
    }

    @Test void deveRejeitarInscricaoEstadualDeMsComDigitoInvalido() {
        ClienteRequest request = new ClienteRequest("Empresa Exemplo", "", "11222333000181", "281234560",
                "MS", "67999999999", "", CondicaoFechamento.MENSAL);
        when(clienteRepository.existsByCnpj("11222333000181")).thenReturn(false);
        assertThatThrownBy(() -> clienteService.criar(request))
                .isInstanceOf(RegraNegocioException.class)
                .hasMessage("A inscrição estadual de MS informada é inválida");
        verify(clienteRepository, never()).save(any(Cliente.class));
    }

    @Test void deveRetornarErroAoBuscarClienteInexistente() {
        when(clienteRepository.findById(99L)).thenReturn(Optional.empty());
        assertThatThrownBy(() -> clienteService.buscarPorId(99L))
                .isInstanceOf(RecursoNaoEncontradoException.class)
                .hasMessage("Cliente não encontrado com o ID 99");
    }

    @Test void deveExcluirClienteExistente() {
        Cliente cliente = new Cliente(); cliente.setId(10L);
        when(clienteRepository.findById(10L)).thenReturn(Optional.of(cliente));
        clienteService.excluir(10L);
        verify(clienteRepository).delete(cliente);
    }
}
