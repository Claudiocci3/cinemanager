package com.cine.cinemanager.controller;
import com.cine.cinemanager.dto.MoviesRespondeDto;

import com.cine.cinemanager.services.MoviesService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/public/movies")
@RequiredArgsConstructor
public class MoviesController {

    private final MoviesService moviesService;

    // GET /public/movies -> Devuelve todas las películas
    // GET /public/movies?title=avatar -> Filtra por título si se envía el parámetro
    @GetMapping
    public ResponseEntity<List<MoviesRespondeDto>> getMovies(@RequestParam(required = false) String title) {
        if (title != null && !title.isBlank()) {
            return ResponseEntity.ok(moviesService.searchByTitle(title));
        }
        return ResponseEntity.ok(moviesService.getAllMovies());
    }
}