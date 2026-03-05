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



import com.projetojpa.entities.Pet;
import com.projetojpa.services.PetService;



@RestController

@RequestMapping("/pets")

public class PetController {



    private final PetService service;



    public PetController(PetService service) {

        this.service = service;

    }



    @GetMapping

    public ResponseEntity<List<Pet>> listarTodos() {

        List<Pet> pets = service.listarTodos();

        return ResponseEntity.ok(pets);

    }



    @GetMapping("/{id}")

    public ResponseEntity<Pet> buscarPorId(@PathVariable Long id) {

    	Pet pet = service.buscarPorId(id);

        if (pet != null) {

            return ResponseEntity.ok(pet);

        } else {

            return ResponseEntity.notFound().build();

        }

    }



    @PostMapping

    public ResponseEntity<Pet> criarPet(@RequestBody Pet pet) {

    	Pet novoPet = service.salvar(pet);

        return ResponseEntity.status(HttpStatus.CREATED).body(novoPet);

    }



    @PutMapping("/{id}")

    public ResponseEntity<Pet> atualizar(@PathVariable Long id, @RequestBody Pet pet) {

    	Pet petAtualizado = service.atualizar(id, pet);

        if (petAtualizado != null) {
        	

            return ResponseEntity.ok(petAtualizado);

        } else {

            return ResponseEntity.notFound().build();

        }

    }



    @DeleteMapping("/{id}")

    public ResponseEntity<String> excluir(@PathVariable Long id) {

        boolean excluido = service.excluir(id);

        if (excluido) {

            return ResponseEntity.ok("Pet apagado com Sucesso!");

        } else {

            return ResponseEntity.notFound().build();

        }

    }

}