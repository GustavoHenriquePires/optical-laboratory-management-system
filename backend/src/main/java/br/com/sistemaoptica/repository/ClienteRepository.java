package br.com.sistemaoptica.repository;

import br.com.sistemaoptica.entity.Cliente;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
    Page<Cliente> findByRazaoSocialContainingIgnoreCaseOrNomeFantasiaContainingIgnoreCase(String razaoSocial, String nomeFantasia, Pageable pageable);
    boolean existsByCnpj(String cnpj);
    boolean existsByCnpjAndIdNot(String cnpj, Long id);
}
