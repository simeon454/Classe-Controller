package com.projetojpa.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.projetojpa.entities.Raca;
import com.projetojpa.services.RacaService;

@RestController
@RequestMapping("/racas")
public class RacaController {

    private final RacaService service;

    public RacaController(RacaService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<Raca>> listarTodos() {
        List<Raca> racas = service.listarTodos();
        return ResponseEntity.ok(racas);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Raca> buscarPorId(@PathVariable Long id) {
        Optional<Raca> raca = service.buscarPorId(id);
        return raca.map(ResponseEntity::ok)
                   .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Raca> criar(@RequestBody Raca raca) {
        Raca novaRaca = service.salvar(raca);
        return ResponseEntity.status(HttpStatus.CREATED).body(novaRaca);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Raca> atualizar(@PathVariable Long id, @RequestBody Raca raca) {
        Optional<Raca> racaAtualizada = service.atualizar(id, raca);
        return racaAtualizada.map(ResponseEntity::ok)
                             .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> excluir(@PathVariable Long id) {
        boolean excluido = service.excluir(id);

        if (excluido) {
            return ResponseEntity.ok("Raça apagada com sucesso!");
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}