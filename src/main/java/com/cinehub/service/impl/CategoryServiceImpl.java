package com.cinehub.service.impl;

import com.cinehub.entity.Category;
import com.cinehub.entity.Film;
import com.cinehub.repository.CategoryRepository;
import com.cinehub.repository.FilmRepository;
import com.cinehub.service.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class CategoryServiceImpl implements CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private FilmRepository filmRepository;

    @Override
    public Category createCategory(Category category) {
        // Vérifier si une catégorie avec le même nom existe déjà
        if (existsByName(category.getName())) {
            throw new RuntimeException("Une catégorie avec le nom " + category.getName() + " existe déjà");
        }
        
        return categoryRepository.save(category);
    }

    @Override
    public Category updateCategory(Long id, Category category) {
        Category existingCategory = categoryRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Catégorie non trouvée avec l'ID: " + id));
        
        // Vérifier si le nouveau nom est déjà utilisé par une autre catégorie
        if (!existingCategory.getName().equals(category.getName()) && 
            existsByName(category.getName())) {
            throw new RuntimeException("Une catégorie avec le nom " + category.getName() + " existe déjà");
        }
        
        // Mettre à jour les champs
        existingCategory.setName(category.getName());
        existingCategory.setDescription(category.getDescription());
        
        return categoryRepository.save(existingCategory);
    }

    @Override
    public void deleteCategory(Long id) {
        Category category = categoryRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Catégorie non trouvée avec l'ID: " + id));
        
        // Vérifier si la catégorie a des films
        if (categoryHasFilms(id)) {
            throw new RuntimeException("Impossible de supprimer la catégorie car elle a des films associés");
        }
        
        categoryRepository.delete(category);
    }

    @Override
    public List<Category> getAllCategories() {
        return categoryRepository.findAll();
    }

    @Override
    public List<Category> searchCategoriesByName(String name) {
        return categoryRepository.findByNameContainingIgnoreCase(name);
    }

    @Override
    public Optional<Category> getCategoryByName(String name) {
        return categoryRepository.findByName(name);
    }

    @Override
    public boolean categoryHasFilms(Long categoryId) {
        return categoryRepository.hasFilms(categoryId);
    }

    @Override
    public boolean categoryExists(Long id) {
        return categoryRepository.existsById(id);
    }

    @Override
    public boolean existsByName(String name) {
        return categoryRepository.existsByName(name);
    }

    @Override
    public long countCategories() {
        return categoryRepository.count();
    }
}