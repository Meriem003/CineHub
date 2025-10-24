package com.cinehub.service;

import com.cinehub.entity.Category;
import com.cinehub.entity.Film;
import java.util.List;
import java.util.Optional;

public interface CategoryService {
    
    // Opérations CRUD de base
    Category createCategory(Category category);
    Category updateCategory(Long id, Category category);
    void deleteCategory(Long id);
    Optional<Category> getCategoryById(Long id);
    List<Category> getAllCategories();
    
    // Recherche
    List<Category> searchCategoriesByName(String name);
    Optional<Category> getCategoryByName(String name);
    
    // Gestion des films
    List<Film> getFilmsByCategory(Long categoryId);
    boolean categoryHasFilms(Long categoryId);
    
    // Validation et vérifications
    boolean categoryExists(Long id);
    boolean existsByName(String name);
    
    // Statistiques
    long countCategories();
}
