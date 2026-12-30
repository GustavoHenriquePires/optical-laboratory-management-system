package br.com.sistemaoptica.dto.comercial;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDate;
import java.util.List;

public record TabelaComercialRequest(@NotBlank @Size(max=100) String nome, @NotNull LocalDate vigenciaInicio,
        LocalDate vigenciaFim, Boolean ativo, List<@Valid RegraComercialRequest> regras) {}
