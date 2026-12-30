package br.com.sistemaoptica.repository;
import br.com.sistemaoptica.entity.MovimentacaoFinanceira;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.time.LocalDate;
import java.util.List;
import br.com.sistemaoptica.entity.NaturezaLancamento;
public interface MovimentacaoFinanceiraRepository extends JpaRepository<MovimentacaoFinanceira,Long> { Optional<MovimentacaoFinanceira> findByChaveIdempotencia(String chaveIdempotencia); List<MovimentacaoFinanceira> findByLancamento_NaturezaAndDataMovimentoBetween(NaturezaLancamento natureza,LocalDate inicio,LocalDate fim); }
