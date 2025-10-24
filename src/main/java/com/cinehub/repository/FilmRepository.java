// FilmRepository.java - VERSION CORRIGÉE
package com.cinehub.repository;

import com.cinehub.entity.Film;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface FilmRepository extends JpaRepository<Film, Long> {
    
    List<Film> findByTitleContainingIgnoreCase(String title);
    List<Film> findByReleaseYear(int releaseYear);
    List<Film> findByRatingGreaterThanEqual(double minRating);
    List<Film> findByDirectorIdDirector(Long directorId);
    List<Film> findByCategoryIdCategory(Long categoryId);
    
    @Query("SELECT f FROM Film f WHERE f.releaseYear = :year AND f.rating >= :minRating")
    List<Film> findByYearAndMinRating(@Param("year") int year, @Param("minRating") double minRating);
    
    boolean existsByTitleAndReleaseYear(String title, int releaseYear);
    Optional<Film> findByTitle(String title);

    default List<Film> findByDirectorId(Long directorId) {
        return findByDirectorIdDirector(directorId);
    }
    
    default List<Film> findByCategoryId(Long categoryId) {
        return findByCategoryIdCategory(categoryId);
    }
}