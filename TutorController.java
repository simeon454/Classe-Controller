package com.projetojpa.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.projetojpa.entities.Tutor;
import com.projetojpa.services.TutorService;

@RestController
@RequestMapping("/tutores")
public class TutorController {

    private final TutorService service;

    public TutorController(TutorService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<Tutor>> listarTodos() {
        List<Tutor> tutor = service.listarTodos();
        return ResponseEntity.ok(tutor);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Tutor> buscarPorId(@PathVariable Long id) {
        Tutor tutor = service.buscarPorId(id);

        if (tutor != null) {
            return ResponseEntity.ok(tutor);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @PostMapping
    public ResponseEntity<Tutor> criarTutor(@RequestBody Tutor tutor) {
        Tutor novoTutor = service.salvar(tutor);
        return ResponseEntity.status(HttpStatus.CREATED).body(novoTutor);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Tutor> atualizar(@PathVariable Long id, @RequestBody Tutor tutor) {
        Tutor tutorAtualizado = service.atualizar(id, tutor);

        if (tutorAtualizado != null) {
            return ResponseEntity.ok(tutorAtualizado);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> excluir(@PathVariable Long id) {
        boolean excluido = service.excluir(id);

        if (excluido) {
            return ResponseEntity.ok("Tutor apagado com sucesso!");
        } else {
            return ResponseEntity.notFound().build();
        }
    }
}