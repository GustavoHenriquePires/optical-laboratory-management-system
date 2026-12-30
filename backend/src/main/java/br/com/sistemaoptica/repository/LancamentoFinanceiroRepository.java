package br.com.sistemaoptica.repository;

import br.com.sistemaoptica.entity.*;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDate;
import java.util.List;

public interface LancamentoFinanceiroRepository extends JpaRepository<LancamentoFinanceiro,Long> {
 List<LancamentoFinanceiro> findByNaturezaAndVencimentoBetweenOrderByVencimentoAsc(NaturezaLancamento natureza,LocalDate inicio,LocalDate fim);
 List<LancamentoFinanceiro> findByClienteIdOrderByVencimentoDesc(Long clienteId);
}
