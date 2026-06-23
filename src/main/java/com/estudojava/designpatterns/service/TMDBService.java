package com.estudojava.designpatterns.service;

import com.estudojava.designpatterns.model.Filme;
import com.estudojava.designpatterns.model.Genre;
import com.estudojava.designpatterns.service.dto.TmdbFilmeResponse;
import com.estudojava.designpatterns.service.dto.TmdbGenreResponse;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

@FeignClient(name = "tmdbClient", url = "${tmdb.baseurl}")
public interface TMDBService {

    // Retorna wrapper com lista de gêneros
    @GetMapping("/genre/movie/list")
    TmdbGenreResponse getGenres(
            @RequestParam("api_key") String apiKey,
            @RequestParam("language") String language
    );

    // Retorna wrapper com lista de filmes paginada
    @GetMapping("/movie/popular")
    TmdbFilmeResponse getFilmesPopulares(
            @RequestParam("api_key") String apiKey,
            @RequestParam("language") String language,
            @RequestParam("page") int page
    );

    @RequestMapping(method = RequestMethod.GET, value = "/genre/{id})")
    Genre getGenreById(
            @RequestParam("api_key") String apiKey,
            @RequestParam("language") String language,
            @PathVariable Long id);

}
