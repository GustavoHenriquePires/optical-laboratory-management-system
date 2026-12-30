package br.com.sistemaoptica.dto.financeiro;
import java.math.BigDecimal;
import java.time.LocalDate;
public record ResumoFinanceiroResponse(LocalDate inicio,LocalDate fim,BigDecimal contasAReceber,BigDecimal recebido,BigDecimal contasAPagar,BigDecimal pago,BigDecimal saldoProjetado) {}
