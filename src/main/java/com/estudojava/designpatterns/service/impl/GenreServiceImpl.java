package com.estudojava.designpatterns.service.impl;

import com.estudojava.designpatterns.model.Filme;
import com.estudojava.designpatterns.model.FilmeRepository;
import com.estudojava.designpatterns.model.Genre;
import com.estudojava.designpatterns.model.GenreRepository;
import com.estudojava.designpatterns.service.GenreService;
import com.estudojava.designpatterns.service.TMDBService;
import com.estudojava.designpatterns.service.dto.TmdbGenreResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class GenreServiceImpl implements GenreService {
    /**
     * Implementação da <b>Strategy</b> {@link GenreService}, a qual pode ser
     * injetada pelo Spring (via {@link Autowired}). Com isso, como essa classe é um
     * {@link Service}, ela será tratada como um <b>Singleton</b>.
     *
     * @author falvojr
     */

    @Autowired
    private GenreRepository genreRepository;

    @Autowired
    private TMDBService tmdbService;

    private final String apiKey;

    public GenreServiceImpl(@Value("${tmdb.api.key}") String apiKey) {
        this.apiKey = apiKey;
    }

    @Override
    public Iterable<Genre> findAll() {
        return genreRepository.findAll();
    }

    @Override
    public Genre findById(long id) {
        Optional<Genre> genre = genreRepository.findById(id);
        return genre.orElse(null);
    }

    @Override
    public void save(Genre genre) {
        genreRepository.save(genre);
    }

    @Override
    public void update(Long id, Genre genre) {
        Optional<Genre> genreBd = genreRepository.findById(id);
        if (genreBd.isPresent()) {
            genreRepository.save(genre);;
        }
    }

    @Override
    public void deleteById(long id) {
        genreRepository.deleteById(id);
    }

    @Override
    public void carregarGenerosTMDB() {
        TmdbGenreResponse response = tmdbService.getGenres(apiKey, "pt-BR");
        genreRepository.saveAll(response.genres());
    }


}
