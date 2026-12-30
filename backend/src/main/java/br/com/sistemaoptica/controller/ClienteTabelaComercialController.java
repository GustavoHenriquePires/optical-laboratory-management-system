package br.com.sistemaoptica.controller;

import br.com.sistemaoptica.entity.Cliente;
import br.com.sistemaoptica.entity.TabelaComercial;
import br.com.sistemaoptica.exception.RecursoNaoEncontradoException;
import br.com.sistemaoptica.repository.ClienteRepository;
import br.com.sistemaoptica.repository.TabelaComercialRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/clientes/{clienteId}/tabela-comercial")
public class ClienteTabelaComercialController {
    private final ClienteRepository clientes; private final TabelaComercialRepository tabelas;
    public ClienteTabelaComercialController(ClienteRepository clientes,TabelaComercialRepository tabelas){this.clientes=clientes;this.tabelas=tabelas;}
    @PutMapping("/{tabelaId}") @Transactional public ResponseEntity<Void> associar(@PathVariable Long clienteId,@PathVariable Long tabelaId){
        Cliente cliente=clientes.findById(clienteId).orElseThrow(()->new RecursoNaoEncontradoException("Cliente não encontrado: "+clienteId));
        TabelaComercial tabela=tabelas.findById(tabelaId).orElseThrow(()->new RecursoNaoEncontradoException("Tabela comercial não encontrada: "+tabelaId));
        cliente.setTabelaComercial(tabela); clientes.save(cliente); return ResponseEntity.noContent().build();
    }
    @DeleteMapping @Transactional public ResponseEntity<Void> remover(@PathVariable Long clienteId){
        Cliente cliente=clientes.findById(clienteId).orElseThrow(()->new RecursoNaoEncontradoException("Cliente não encontrado: "+clienteId));
        cliente.setTabelaComercial(null); clientes.save(cliente); return ResponseEntity.noContent().build();
    }
}
