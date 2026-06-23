package com.estudojava.designpatterns.service.impl;

import com.estudojava.designpatterns.model.Filme;
import com.estudojava.designpatterns.model.FilmeRepository;
import com.estudojava.designpatterns.model.Genre;
import com.estudojava.designpatterns.model.GenreRepository;
import com.estudojava.designpatterns.service.FilmeService;
import com.estudojava.designpatterns.service.TMDBService;
import com.estudojava.designpatterns.service.dto.FilmeTMDB;
import com.estudojava.designpatterns.service.dto.TmdbFilmeResponse;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class FilmeServiceImpl implements FilmeService {

    private static final Logger LOGGER = LoggerFactory.getLogger(FilmeServiceImpl.class);

    /**
     * Implementação da <b>Strategy</b> {@link FilmeService}, a qual pode ser
     * injetada pelo Spring (via {@link Autowired}). Com isso, como essa classe é um
     * {@link Service}, ela será tratada como um <b>Singleton</b>.
     *
     * @author dhbart
     */

    private final String apiKey;
    private final ObjectMapper objectMapper;
    // Singleton: Injetar os componentes do Spring com @Autowired.
    @Autowired
    private FilmeRepository filmeRepository;
    @Autowired
    private GenreRepository genreRepository;

    @Autowired
    private TMDBService tmdbService;

    public FilmeServiceImpl(@Value("${tmdb.api.key}") String apiKey, FilmeRepository filmeRepository, ObjectMapper objectMapper) {
        this.apiKey = apiKey;
        this.filmeRepository = filmeRepository;
        this.objectMapper = objectMapper;
    }

    @Override
    public Iterable<Filme> findAll() {
        return filmeRepository.findAll();
    }

    @Override
    public Filme findById(long id) {
        Optional<Filme> filme = filmeRepository.findById(id);
        return filme.orElseGet(null);
    }

    @Override
    public void save(Filme filme) {
        salvaFilmeEGenero(filme);
    }


    @Override
    public void deleteById(long id) {
        filmeRepository.deleteById(id);
    }

    @Override
    public void update(Long id, Filme filme) {
        Optional<Filme> filmeBd = filmeRepository.findById(id);
        if (filmeBd.isPresent()) {
            salvaFilmeEGenero(filme);
        }

    }

    private void salvaFilmeEGenero(Filme filme) {
        List<Genre> genres = filme.getGenre();
        if (genres == null) {
            filmeRepository.save(filme);
            return;
        }

        genres.forEach((genre) -> {
            Long idGenre = genre.getId();
            genreRepository.findById(idGenre).orElseGet(() -> {
                Genre newgenre = tmdbService.getGenreById(apiKey, "pt-BR", idGenre);
                genreRepository.save(newgenre);
                return newgenre;
            } ) ;
        });
        filmeRepository.save(filme);
    }

    @Override
    public void carregarFilmesTMDB() {
        int totalPages = 1;
        for (int pagina = 1; pagina <= Math.min(totalPages, 10); pagina++) {
            TmdbFilmeResponse response = tmdbService.getFilmesPopulares(apiKey, "pt-BR", pagina);
            totalPages = response.total_pages();
            LOGGER.info("Resposta TMDB pagina {}: {}", pagina, toJson(response));

            for (FilmeTMDB filmeTmdb : response.results()) {
                LOGGER.info("Filme recebido da TMDB: {}", toJson(filmeTmdb));

                if (filmeTmdb.getTmdbId() == null) {
                    LOGGER.warn("Filme ignorado porque veio sem tmdbId: {}", toJson(filmeTmdb));
                    continue;
                }

                if (filmeRepository.existsByTmdbId(filmeTmdb.getTmdbId())) {
                    LOGGER.info("Filme ja cadastrado. tmdbId={}, title={}", filmeTmdb.getTmdbId(), filmeTmdb.getTitle());
                    continue;
                }

                Filme filme = new Filme();

                filme.setTmdbId(filmeTmdb.getTmdbId());
                filme.setTitle(filmeTmdb.getTitle());
                filme.setOriginalLanguage(filmeTmdb.getOriginalLanguage());
                filme.setOriginalTitle(filmeTmdb.getOriginalTitle());
                filme.setGenre(buscarGenres(filmeTmdb.getGenreIds()));

                LOGGER.info("Filme preparado para gravacao: {}", toJson(filme));
                Filme filmeSalvo = filmeRepository.save(filme);
                LOGGER.info("Filme gravado: id={}, tmdbId={}, title={}", filmeSalvo.getId(), filmeSalvo.getTmdbId(), filmeSalvo.getTitle());
            }
            //filmeRepository.saveAll(response.results());
        }
    }

    private List<Genre> buscarGenres(List<Long> genreIds) {
        if (genreIds == null) {
            return List.of();
        }

        List<Genre> genres = new ArrayList<>();
        for (Long genreId : genreIds) {
            genreRepository.findById(genreId).ifPresentOrElse(
                    genres::add,
                    () -> LOGGER.warn("Genre nao encontrado no banco. genreId={}", genreId)
            );
        }
        return genres;
    }

    private String toJson(Object object) {
        try {
            return objectMapper.writeValueAsString(object);
        } catch (JsonProcessingException exception) {
            return String.valueOf(object);
        }
    }

}
