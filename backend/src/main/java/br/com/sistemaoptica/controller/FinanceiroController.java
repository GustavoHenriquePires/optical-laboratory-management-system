package br.com.sistemaoptica.controller;

import br.com.sistemaoptica.dto.financeiro.*;
import br.com.sistemaoptica.entity.NaturezaLancamento;
import br.com.sistemaoptica.service.FinanceiroService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.net.URI;
import java.time.LocalDate;
import java.util.List;

@RestController @RequestMapping("/financeiro")
public class FinanceiroController {
 private final FinanceiroService service;
 public FinanceiroController(FinanceiroService service){this.service=service;}
 @GetMapping("/lancamentos") public List<LancamentoFinanceiroResponse> listar(@RequestParam(required=false) NaturezaLancamento natureza,@RequestParam(required=false) Long clienteId){return service.listar(natureza,clienteId);}
 @PostMapping("/lancamentos") public ResponseEntity<LancamentoFinanceiroResponse> criar(@Valid @RequestBody LancamentoFinanceiroRequest r){LancamentoFinanceiroResponse x=service.criar(r);return ResponseEntity.created(URI.create("/financeiro/lancamentos/"+x.id())).body(x);}
 @PostMapping("/lancamentos/{id}/liquidacoes") public LancamentoFinanceiroResponse liquidar(@PathVariable Long id,@Valid @RequestBody LiquidacaoFinanceiraRequest r){return service.liquidar(id,r);}
 @GetMapping("/resumo") public ResumoFinanceiroResponse resumo(@RequestParam LocalDate inicio,@RequestParam LocalDate fim){return service.resumo(inicio,fim);}
}
