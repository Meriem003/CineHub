package com.cinehub.controller;

import com.cinehub.entity.Film;
import com.cinehub.service.FilmService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/films")
public class FilmController {

    @Autowired
    private FilmService filmService;

    @PostMapping
    public ResponseEntity<Film> createFilm(@RequestBody Film film) {
        try {
            Film savedFilm = filmService.createFilm(film);
            return ResponseEntity.ok(savedFilm);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(null);
        }
    }

    @GetMapping
    public ResponseEntity<List<Film>> getAllFilms() {
        List<Film> films = filmService.getAllFilms();
        return ResponseEntity.ok(films);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Film> getFilmById(@PathVariable Long id) {
        Optional<Film> film = filmService.getFilmById(id);
        return film.map(ResponseEntity::ok)
                  .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Film> updateFilm(@PathVariable Long id, @RequestBody Film film) {
        try {
            Film updatedFilm = filmService.updateFilm(id, film);
            return ResponseEntity.ok(updatedFilm);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteFilm(@PathVariable Long id) {
        try {
            filmService.deleteFilm(id);
            return ResponseEntity.ok("Film supprimé avec succès");
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/search")
    public ResponseEntity<List<Film>> searchFilms(@RequestParam String title) {
        List<Film> films = filmService.searchFilmsByTitle(title);
        return ResponseEntity.ok(films);
    }

    @GetMapping("/year/{year}")
    public ResponseEntity<List<Film>> getFilmsByYear(@PathVariable int year) {
        List<Film> films = filmService.getFilmsByReleaseYear(year);
        return ResponseEntity.ok(films);
    }

    @GetMapping("/rating/{minRating}")
    public ResponseEntity<List<Film>> getFilmsByMinRating(@PathVariable double minRating) {
        List<Film> films = filmService.getFilmsByMinRating(minRating);
        return ResponseEntity.ok(films);
    }

    @GetMapping("/director/{directorId}")
    public ResponseEntity<List<Film>> getFilmsByDirector(@PathVariable Long directorId) {
        List<Film> films = filmService.getFilmsByDirector(directorId);
        return ResponseEntity.ok(films);
    }

    @GetMapping("/category/{categoryId}")
    public ResponseEntity<List<Film>> getFilmsByCategory(@PathVariable Long categoryId) {
        List<Film> films = filmService.getFilmsByCategory(categoryId);
        return ResponseEntity.ok(films);
    }

    @GetMapping("/stats/count")
    public ResponseEntity<Long> getFilmsCount() {
        long count = filmService.countFilms();
        return ResponseEntity.ok(count);
    }

    @GetMapping("/stats/average-rating")
    public ResponseEntity<Double> getAverageRating() {
        double average = filmService.getAverageRating();
        return ResponseEntity.ok(average);
    }
}