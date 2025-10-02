package com.atividade.spring.controller;

import com.atividade.spring.controller.DTOs.CreateLivrosDTO;
import com.atividade.spring.model.Livros;
import com.atividade.spring.service.LivrosService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/livros")
public class LivrosController {

    private LivrosService livrosService;

    public LivrosController(LivrosService livrosService){
        this.livrosService = livrosService;
    }

    @PostMapping
    public ResponseEntity<Livros> create(@RequestBody CreateLivrosDTO createLivrosDTO) {
        var user = livrosService.createLivro(createLivrosDTO);
        return ResponseEntity
                .created(URI.create("/users/" + user.getId()))
                .body(user);
    }

    @GetMapping
    public ResponseEntity<List<Livros>> listaLivros() {
        List livros = livrosService.listLivros();
        return ResponseEntity.ok(livros);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Livros> getLivroById(@PathVariable("id") String id) {
        var livro = livrosService.getLivroById(id);

        return ResponseEntity.ok(livro.get());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Void> updateLivro(@PathVariable("id") String id,
                                            @RequestBody CreateLivrosDTO createLivrosDTO) {
        livrosService.updateUser(id, createLivrosDTO);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteLivro (@PathVariable("id") String id) {
        livrosService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }
}
