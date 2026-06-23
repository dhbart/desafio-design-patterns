package com.estudojava.designpatterns.service;

import com.estudojava.designpatterns.model.Filme;
import com.estudojava.designpatterns.model.Genre;

public interface FilmeService {
    Iterable<Filme> findAll();

    Filme findById(long id);

    void save(Filme filme);

    void update(Long id, Filme filme);

    void deleteById(long id);

    void carregarFilmesTMDB();
}
