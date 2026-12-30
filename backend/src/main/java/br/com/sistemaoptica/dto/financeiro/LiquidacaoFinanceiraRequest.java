package br.com.sistemaoptica.dto.financeiro;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDate;

public record LiquidacaoFinanceiraRequest(@NotNull @DecimalMin("0.01") BigDecimal valor,@NotNull LocalDate dataMovimento,@Size(max=80) String forma,@Size(max=80) String chaveIdempotencia) {}
