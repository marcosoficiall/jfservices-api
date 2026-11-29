package com.jfservices.jfservices_api.controller;

import com.jfservices.jfservices_api.model.Orcamento;
import com.jfservices.jfservices_api.service.OrcamentoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@CrossOrigin("*")
@RestController
@RequestMapping("/api/orcamentos")
public class OrcamentoController {

    private final OrcamentoService orcamentoService;

    public OrcamentoController(OrcamentoService orcamentoService) {
        this.orcamentoService = orcamentoService;
    }

    @GetMapping
    public ResponseEntity<List<Orcamento>> listar() {
        return ResponseEntity.ok(orcamentoService.buscarTodos());
    }

    @PostMapping
    public ResponseEntity<Orcamento> criar(@RequestBody Orcamento orcamento) {
        Orcamento novoOrcamento = orcamentoService.salvar(orcamento);
        return ResponseEntity.status(HttpStatus.CREATED).body(novoOrcamento);
    }
}
