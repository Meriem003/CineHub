package com.cinehub.service;

import com.cinehub.entity.Film;
import java.util.List;
import java.util.Optional;

public interface FilmService {
    
    // Opérations CRUD de base
    Film createFilm(Film film);
    Film updateFilm(Long id, Film film);
    void deleteFilm(Long id);
    Optional<Film> getFilmById(Long id);
    List<Film> getAllFilms();
    
    // Recherche et filtrage
    List<Film> searchFilmsByTitle(String title);
    List<Film> getFilmsByReleaseYear(int releaseYear);
    List<Film> getFilmsByMinRating(double minRating);
    List<Film> getFilmsByDirector(Long directorId);
    List<Film> getFilmsByCategory(Long categoryId);
    List<Film> getFilmsByYearAndMinRating(int year, double minRating);
    
    // Validation et vérifications
    boolean existsByTitleAndYear(String title, int releaseYear);
    boolean filmExists(Long id);
    
    // Statistiques
    long countFilms();
    double getAverageRating();
}