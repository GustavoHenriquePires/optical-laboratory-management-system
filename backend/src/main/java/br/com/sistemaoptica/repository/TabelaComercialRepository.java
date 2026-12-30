package br.com.sistemaoptica.repository;

import br.com.sistemaoptica.entity.TabelaComercial;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TabelaComercialRepository extends JpaRepository<TabelaComercial, Long> {
    List<TabelaComercial> findAllByOrderByNomeAsc();
}
