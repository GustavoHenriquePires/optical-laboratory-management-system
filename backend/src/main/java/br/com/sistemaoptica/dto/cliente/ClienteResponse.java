package br.com.sistemaoptica.dto.cliente;

import br.com.sistemaoptica.entity.CondicaoFechamento;
import java.time.LocalDateTime;

public record ClienteResponse(Long id, String razaoSocial, String nomeFantasia, String cnpj,
        String inscricaoEstadual, String uf, String telefone, String email,
        CondicaoFechamento condicaoFechamento, LocalDateTime dataCadastro) {}
