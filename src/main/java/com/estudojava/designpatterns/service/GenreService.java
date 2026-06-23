package com.estudojava.designpatterns.service;

import com.estudojava.designpatterns.model.Genre;

public interface GenreService {
    Iterable<Genre> findAll();

    Genre findById(long id);
    void save(Genre genre);
    void update(Long id, Genre genre);
    void deleteById(long id);

    void carregarGenerosTMDB();
}
