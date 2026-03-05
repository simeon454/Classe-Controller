package com.projetojpa.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.projetojpa.entities.Tipo;
import com.projetojpa.services.TipoService;

@RestController
@RequestMapping("/chips")
public class TipoController {

    private final TipoService service;

    public TipoController(TipoService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<Tipo>> listarTodos() {
        List<Tipo> tipo = service.listarTodos();
        return ResponseEntity.ok(tipo);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Tipo> buscarPorId(@PathVariable Long id) {
        Tipo tipo = service.buscarPorId(id);

        if (tipo != null) {
            return ResponseEntity.ok(tipo);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<Tipo> criarTipo(@RequestBody Tipo tipo) {
        Tipo novoTipo = service.salvar(tipo);
        return ResponseEntity.status(HttpStatus.CREATED).body(novoTipo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Tipo> atualizar(@PathVariable Long id, @RequestBody Tipo tipo) {
        Tipo tipoAtualizado = service.atualizar(id, tipo);

        if (tipoAtualizado != null) {
            return ResponseEntity.ok(tipoAtualizado);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> excluir(@PathVariable Long id) {
        boolean excluido = service.excluir(id);

        if (excluido) {
            return ResponseEntity.ok("Chip apagado com sucesso!");
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}