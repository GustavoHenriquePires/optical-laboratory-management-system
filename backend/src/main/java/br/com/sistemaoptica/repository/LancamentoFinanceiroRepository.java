package br.com.sistemaoptica.repository;

import br.com.sistemaoptica.entity.*;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import jakarta.persistence.LockModeType;
import java.util.Optional;
import java.time.LocalDate;
import java.util.List;

public interface LancamentoFinanceiroRepository extends JpaRepository<LancamentoFinanceiro,Long> {
 @Lock(LockModeType.PESSIMISTIC_WRITE) Optional<LancamentoFinanceiro> findWithLockingById(Long id);
 List<LancamentoFinanceiro> findByNaturezaAndVencimentoBetweenOrderByVencimentoAsc(NaturezaLancamento natureza,LocalDate inicio,LocalDate fim);
 List<LancamentoFinanceiro> findByClienteIdOrderByVencimentoDesc(Long clienteId);
}
