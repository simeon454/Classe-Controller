package com.projetojpa.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.projetojpa.entities.Chip;

import com.projetojpa.services.ChipService;

@RestController
@RequestMapping("/chips")
public class ChipController {

    private final ChipService service;

    public ChipController(ChipService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<Chip>> listarTodos() {

        List<Chip> chips = service.listarTodos();
        return ResponseEntity.ok(chips);
    }
    @GetMapping("/{id}")

    public ResponseEntity<Chip> buscarPorId(@PathVariable Long id) {
        Chip chip = service.buscarPorId(id);

        if (chip != null) {
            return ResponseEntity.ok(chip);
            
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    @PostMapping
    public ResponseEntity<Chip> criarChip(@RequestBody Chip chip) {

        Chip novoChip = service.salvar(chip);
        return ResponseEntity.status(HttpStatus.CREATED).body(novoChip);
    }
    @PutMapping("/{id}")

    public ResponseEntity<Chip> atualizar(@PathVariable Long id, @RequestBody Chip chip) {
        Chip chipAtualizado = service.atualizar(id, chip);

        if (chipAtualizado != null) {
            return ResponseEntity.ok(chipAtualizado);

        } else {
            return ResponseEntity.notFound().build();

    }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<String> excluir(@PathVariable Long id) {

        boolean excluido = service.excluir(id);

        if (excluido) {
            return ResponseEntity.ok("Chip apagado com Sucesso!");

        } else {
            return ResponseEntity.notFound().build();

    }

    }

    }