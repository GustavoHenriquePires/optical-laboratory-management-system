package br.com.sistemaoptica.repository;
import br.com.sistemaoptica.entity.MovimentacaoFinanceira;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
public interface MovimentacaoFinanceiraRepository extends JpaRepository<MovimentacaoFinanceira,Long> { Optional<MovimentacaoFinanceira> findByChaveIdempotencia(String chaveIdempotencia); }
