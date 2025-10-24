package com.cinehub.service;

import com.cinehub.entity.Director;
import com.cinehub.entity.Film;
import java.util.List;
import java.util.Optional;

public interface DirectorService {
    
    // Opérations CRUD de base
    Director createDirector(Director director);
    Director updateDirector(Long id, Director director);
    void deleteDirector(Long id);
    Optional<Director> getDirectorById(Long id);
    List<Director> getAllDirectors();
    
    // Recherche
    List<Director> searchDirectorsByName(String name);
    List<Director> getDirectorsByNationality(String nationality);
    Optional<Director> getDirectorByFullName(String firstName, String lastName);
    
    // Gestion des films
    List<Film> getDirectorFilmography(Long directorId);  // ✅ CETTE MÉTHODE ÉTAIT MANQUANTE
    boolean directorHasFilms(Long directorId);
    
    // Validation et vérifications
    boolean directorExists(Long id);
    boolean existsByFullName(String firstName, String lastName);
    
    // Statistiques
    long countDirectors();
}