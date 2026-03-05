package com.projetojpa.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.projetojpa.entities.Vacinacao;
import com.projetojpa.services.VacinacaoService;

@RestController
@RequestMapping("/vacinacao")
public class VacinacaoController {

    private final VacinacaoService service;

    public VacinacaoController(VacinacaoService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<Vacinacao>> listarTodos() {
        List<Vacinacao> vacinacao = service.listarTodos();
        return ResponseEntity.ok(vacinacao);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Vacinacao> buscarPorId(@PathVariable Long id) {

        Vacinacao vacinacao = service.buscarPorId(id);

        if (vacinacao != null) {
            return ResponseEntity.ok(vacinacao);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<Vacinacao> criar(@RequestBody Vacinacao vacinacao) {

        Vacinacao novaVacinacao = service.salvar(vacinacao);
        return ResponseEntity.status(HttpStatus.CREATED).body(novaVacinacao);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Vacinacao> atualizar(@PathVariable Long id, @RequestBody Vacinacao vacinacao) {

        Vacinacao vacinacaoAtualizada = service.atualizar(id, vacinacao);

        if (vacinacaoAtualizada != null) {
            return ResponseEntity.ok(vacinacaoAtualizada);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> excluir(@PathVariable Long id) {

        boolean excluido = service.excluir(id);

        if (excluido) {
            return ResponseEntity.ok("Vacinação apagada com sucesso!");
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}