package br.com.sistemaoptica.dto.financeiro;
import br.com.sistemaoptica.entity.NaturezaLancamento;
import br.com.sistemaoptica.entity.StatusLancamento;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
public record LancamentoFinanceiroResponse(Long id,NaturezaLancamento natureza,String descricao,Long clienteId,String cliente,Long pedidoId,
 BigDecimal valor,BigDecimal valorLiquidado,BigDecimal saldo,LocalDate vencimento,StatusLancamento status,List<Movimento> movimentacoes) {
 public record Movimento(Long id,BigDecimal valor,LocalDate dataMovimento,String forma) {}
}
