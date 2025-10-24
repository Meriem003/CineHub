package com.cinehub.repository;

import com.cinehub.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Long> {
    
    List<Category> findByNameContainingIgnoreCase(String name);
    Optional<Category> findByName(String name);
    @Query("SELECT COUNT(f) > 0 FROM Film f WHERE f.category.id = :categoryId")
    boolean hasFilms(@Param("categoryId") Long categoryId);
    boolean existsByName(String name);
}
