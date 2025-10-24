package com.cinehub.repository;

import com.cinehub.entity.Director;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DirectorRepository extends JpaRepository<Director, Long> {
    
    List<Director> findByLastNameContainingIgnoreCase(String lastName);    
    Optional<Director> findByFirstNameAndLastName(String firstName, String lastName);
    List<Director> findByNationality(String nationality);
    @Query("SELECT COUNT(f) > 0 FROM Film f WHERE f.director.id = :directorId")
    boolean hasFilms(@Param("directorId") Long directorId);       
    @Query("SELECT d FROM Director d WHERE LOWER(CONCAT(d.firstName, ' ', d.lastName)) LIKE LOWER(CONCAT('%', :name, '%'))")
    List<Director> findByFullNameContainingIgnoreCase(@Param("name") String name);
}
