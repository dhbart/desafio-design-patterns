package com.estudojava.designpatterns.controller;

import com.estudojava.designpatterns.model.Filme;
import com.estudojava.designpatterns.service.FilmeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("filmes")
public class FilmeController {
    @Autowired
    private FilmeService filmeService;

    @GetMapping
    public ResponseEntity<Iterable<Filme>> findAll() {
        return ResponseEntity.ok(filmeService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Filme> findByID(@PathVariable Long id) {
        return ResponseEntity.ok(filmeService.findById(id));
    }

    @PostMapping
    public ResponseEntity<Filme> save(@RequestBody Filme Filme) {
        filmeService.save(Filme);
        return ResponseEntity.ok(Filme);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Filme> update(@PathVariable Long id, @RequestBody Filme Filme) {
        filmeService.update(id, Filme);
        return ResponseEntity.ok(Filme);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable Long id) {
        filmeService.deleteById(id);
        return ResponseEntity.ok().build();
    }


}
