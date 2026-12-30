package br.com.sistemaoptica.dto.comercial;

import br.com.sistemaoptica.entity.TipoRegraComercial;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public record TabelaComercialResponse(Long id, String nome, LocalDate vigenciaInicio, LocalDate vigenciaFim,
        Boolean ativo, List<Regra> regras) {
    public record Regra(Long id, Long servicoId, String servico, TipoRegraComercial tipo, BigDecimal valor) {}
}
