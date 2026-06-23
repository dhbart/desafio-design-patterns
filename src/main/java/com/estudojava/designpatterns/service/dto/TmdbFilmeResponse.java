package com.estudojava.designpatterns.service.dto;

import java.util.List;

public record TmdbFilmeResponse(
        List<FilmeTMDB> results,
        int total_pages
) {}