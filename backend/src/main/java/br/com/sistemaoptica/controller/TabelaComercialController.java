package br.com.sistemaoptica.controller;

import br.com.sistemaoptica.dto.comercial.TabelaComercialRequest;
import br.com.sistemaoptica.dto.comercial.TabelaComercialResponse;
import br.com.sistemaoptica.service.TabelaComercialService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/tabelas-comerciais")
public class TabelaComercialController {
    private final TabelaComercialService service;
    public TabelaComercialController(TabelaComercialService service){this.service=service;}
    @GetMapping public List<TabelaComercialResponse> listar(){return service.listar();}
    @GetMapping("/{id}") public TabelaComercialResponse buscar(@PathVariable Long id){return service.buscar(id);}
    @PostMapping public ResponseEntity<TabelaComercialResponse> criar(@Valid @RequestBody TabelaComercialRequest request){TabelaComercialResponse r=service.criar(request);return ResponseEntity.created(URI.create("/tabelas-comerciais/"+r.id())).body(r);}
    @PutMapping("/{id}") public TabelaComercialResponse atualizar(@PathVariable Long id,@Valid @RequestBody TabelaComercialRequest request){return service.atualizar(id,request);}
}
