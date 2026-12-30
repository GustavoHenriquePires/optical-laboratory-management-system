package br.com.sistemaoptica.dto.financeiro;

import br.com.sistemaoptica.entity.NaturezaLancamento;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;

public record LancamentoFinanceiroRequest(@NotNull NaturezaLancamento natureza,@NotBlank @Size(max=180) String descricao,
 Long clienteId,Long pedidoId,@NotNull @DecimalMin("0.01") BigDecimal valor,@NotNull LocalDate vencimento) {}
