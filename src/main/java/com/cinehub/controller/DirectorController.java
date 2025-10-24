package com.cinehub.controller;

import com.cinehub.entity.Director;
import com.cinehub.entity.Film;
import com.cinehub.service.DirectorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/directors")
public class DirectorController {

    @Autowired
    private DirectorService directorService;

    @PostMapping
    public ResponseEntity<Director> createDirector(@RequestBody Director director) {
        try {
            Director savedDirector = directorService.createDirector(director);
            return ResponseEntity.ok(savedDirector);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(null);
        }
    }

    @GetMapping
    public ResponseEntity<List<Director>> getAllDirectors() {
        List<Director> directors = directorService.getAllDirectors();
        return ResponseEntity.ok(directors);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Director> getDirectorById(@PathVariable Long id) {
        Optional<Director> director = directorService.getDirectorById(id);
        return director.map(ResponseEntity::ok)
                      .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Director> updateDirector(@PathVariable Long id, @RequestBody Director director) {
        try {
            Director updatedDirector = directorService.updateDirector(id, director);
            return ResponseEntity.ok(updatedDirector);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteDirector(@PathVariable Long id) {
        try {
            directorService.deleteDirector(id);
            return ResponseEntity.ok("Réalisateur supprimé avec succès");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/search")
    public ResponseEntity<List<Director>> searchDirectors(@RequestParam String name) {
        List<Director> directors = directorService.searchDirectorsByName(name);
        return ResponseEntity.ok(directors);
    }

    @GetMapping("/nationality/{nationality}")
    public ResponseEntity<List<Director>> getDirectorsByNationality(@PathVariable String nationality) {
        List<Director> directors = directorService.getDirectorsByNationality(nationality);
        return ResponseEntity.ok(directors);
    }

    @GetMapping("/{id}/filmography")
    public ResponseEntity<List<Film>> getDirectorFilmography(@PathVariable Long id) {
        List<Film> films = directorService.getDirectorFilmography(id);
        return ResponseEntity.ok(films);
    }

    @GetMapping("/stats/count")
    public ResponseEntity<Long> getDirectorsCount() {
        long count = directorService.countDirectors();
        return ResponseEntity.ok(count);
    }
}