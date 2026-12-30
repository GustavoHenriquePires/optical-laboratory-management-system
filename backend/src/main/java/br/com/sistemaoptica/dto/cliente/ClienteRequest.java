package br.com.sistemaoptica.dto.cliente;

import br.com.sistemaoptica.entity.CondicaoFechamento;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import org.hibernate.validator.constraints.br.CNPJ;

public record ClienteRequest(
        @NotBlank(message = "A razão social é obrigatória") @Size(min = 3, max = 120) String razaoSocial,
        @Size(max = 120) String nomeFantasia,
        @NotBlank(message = "O CNPJ é obrigatório") @CNPJ(message = "O CNPJ informado é inválido") String cnpj,
        @Pattern(regexp = "^(|[0-9.\\-/]{2,20})$", message = "A inscrição estadual deve conter apenas números e pontuação") String inscricaoEstadual,
        @NotBlank(message = "A UF é obrigatória") @Pattern(regexp = "^(AC|AL|AP|AM|BA|CE|DF|ES|GO|MA|MT|MS|MG|PA|PB|PR|PE|PI|RJ|RN|RS|RO|RR|SC|SP|SE|TO)$", message = "Informe uma UF válida") String uf,
        @NotBlank(message = "O telefone é obrigatório") @Pattern(regexp = "^(?:\\d{10,11}|\\(\\d{2}\\)\\s?\\d{4,5}-\\d{4})$", message = "Informe um telefone com DDD") String telefone,
        @Email(message = "O e-mail informado é inválido") @Size(max = 150) String email,
        @NotNull(message = "A condição de fechamento é obrigatória") CondicaoFechamento condicaoFechamento
) {}
