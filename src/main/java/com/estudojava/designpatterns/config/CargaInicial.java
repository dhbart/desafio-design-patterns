package com.estudojava.designpatterns.config;

import com.estudojava.designpatterns.service.FilmeService;
import com.estudojava.designpatterns.service.GenreService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class CargaInicial implements CommandLineRunner {

    private final FilmeService filmeService;
    private final GenreService genreService;

    public CargaInicial(FilmeService filmeService, GenreService genreService) {
        this.filmeService = filmeService;
        this.genreService = genreService;
    }

    @Override
    public void run(String... args) {
        genreService.carregarGenerosTMDB();
        filmeService.carregarFilmesTMDB();
    }
}