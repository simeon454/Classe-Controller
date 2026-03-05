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

import com.projetojpa.entities.Endereco;

import com.projetojpa.services.EnderecoService;

@RestController
@RequestMapping("/Endereco")
public class EnderecoController {

    private final EnderecoService service;

    public EnderecoController(EnderecoService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<List<Endereco>> listarTodos() {

        List<Endereco> endereco = service.listarTodos();
        return ResponseEntity.ok(endereco);
    }
    @GetMapping("/{id}")

    public ResponseEntity<Endereco> buscarPorId(@PathVariable Long id) {
    	Endereco endereco = service.buscarPorId(id);

        if (endereco != null) {
            return ResponseEntity.ok(endereco);
            
        } else {
            return ResponseEntity.notFound().build();
        }
    }
    @PostMapping
    public ResponseEntity<Endereco> criarEndereco(@RequestBody Endereco endereco) {

    	Endereco novoEndereco = service.salvar(endereco);
        return ResponseEntity.status(HttpStatus.CREATED).body(novoEndereco);
    }
    @PutMapping("/{id}")

    public ResponseEntity<Endereco> atualizar(@PathVariable Long id, @RequestBody Endereco endereco) {
    	Endereco enderecoAtualizado = service.atualizar(id, endereco);

        if (enderecoAtualizado != null) {
            return ResponseEntity.ok(enderecoAtualizado);

        } else {
            return ResponseEntity.notFound().build();

    }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<String> excluir(@PathVariable Long id) {

        boolean excluido = service.excluir(id);

        if (excluido) {
            return ResponseEntity.ok("Endereco apagado com Sucesso!");

        } else {
            return ResponseEntity.notFound().build();

    }

    }

    }