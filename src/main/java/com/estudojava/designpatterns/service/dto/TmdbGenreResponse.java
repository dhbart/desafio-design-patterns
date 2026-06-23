package com.estudojava.designpatterns.service.dto;

import com.estudojava.designpatterns.model.Genre;

import java.util.List;

public record TmdbGenreResponse(List<Genre> genres) {}