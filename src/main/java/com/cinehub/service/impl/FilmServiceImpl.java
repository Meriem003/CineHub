package com.cinehub.service.impl;

import com.cinehub.entity.Film;
import com.cinehub.entity.Director;
import com.cinehub.entity.Category;
import com.cinehub.repository.FilmRepository;
import com.cinehub.repository.DirectorRepository;
import com.cinehub.repository.CategoryRepository;
import com.cinehub.service.FilmService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class FilmServiceImpl implements FilmService {

    @Autowired
    private FilmRepository filmRepository;

    @Autowired
    private DirectorRepository directorRepository;

    @Autowired
    private CategoryRepository categoryRepository;

    @Override
    public Film createFilm(Film film) {
        if (film.getDirector() == null || film.getDirector().getIdDirector() == null) {
            throw new RuntimeException("Le réalisateur est obligatoire");
        }
        if (film.getCategory() == null || film.getCategory().getIdCategory() == null) {
            throw new RuntimeException("La catégorie est obligatoire");
        }
        
        // Charger le director et category complets
        Director director = directorRepository.findById(film.getDirector().getIdDirector())
            .orElseThrow(() -> new RuntimeException("Réalisateur non trouvé"));
        Category category = categoryRepository.findById(film.getCategory().getIdCategory())
            .orElseThrow(() -> new RuntimeException("Catégorie non trouvée"));
        
        film.setDirector(director);
        film.setCategory(category);
        
        return filmRepository.save(film);
    }

    @Override
    public Film updateFilm(Long id, Film film) {
        Film existingFilm = filmRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Film non trouvé avec l'ID: " + id));
        
        existingFilm.setTitle(film.getTitle());
        existingFilm.setReleaseYear(film.getReleaseYear());
        existingFilm.setDuration(film.getDuration());
        existingFilm.setSynopsis(film.getSynopsis());
        existingFilm.setRating(film.getRating());
        
        if (film.getDirector() != null && film.getDirector().getIdDirector() != null) {
            Director director = directorRepository.findById(film.getDirector().getIdDirector())
                .orElseThrow(() -> new RuntimeException("Réalisateur non trouvé"));
            existingFilm.setDirector(director);
        }
        
        if (film.getCategory() != null && film.getCategory().getIdCategory() != null) {
            Category category = categoryRepository.findById(film.getCategory().getIdCategory())
                .orElseThrow(() -> new RuntimeException("Catégorie non trouvée"));
            existingFilm.setCategory(category);
        }
        
        return filmRepository.save(existingFilm);
    }

    @Override
    public void deleteFilm(Long id) {
        Film film = filmRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Film non trouvé avec l'ID: " + id));
        filmRepository.delete(film);
    }

    @Override
    public Optional<Film> getFilmById(Long id) {
        return filmRepository.findById(id);
    }

    @Override
    public List<Film> getAllFilms() {
        return filmRepository.findAll();
    }

    @Override
    public List<Film> searchFilmsByTitle(String title) {
        return filmRepository.findByTitleContainingIgnoreCase(title);
    }

    @Override
    public List<Film> getFilmsByReleaseYear(int releaseYear) {
        return filmRepository.findByReleaseYear(releaseYear);
    }

    @Override
    public List<Film> getFilmsByMinRating(double minRating) {
        return filmRepository.findByRatingGreaterThanEqual(minRating);
    }

    @Override
    public List<Film> getFilmsByDirector(Long directorId) {
        return filmRepository.findByDirectorId(directorId);
    }

    @Override
    public List<Film> getFilmsByCategory(Long categoryId) {
        return filmRepository.findByCategoryId(categoryId);
    }

    @Override
    public List<Film> getFilmsByYearAndMinRating(int year, double minRating) {
        return filmRepository.findByYearAndMinRating(year, minRating);
    }

    @Override
    public boolean existsByTitleAndYear(String title, int releaseYear) {
        return filmRepository.existsByTitleAndReleaseYear(title, releaseYear);
    }

    @Override
    public boolean filmExists(Long id) {
        return filmRepository.existsById(id);
    }

    @Override
    public long countFilms() {
        return filmRepository.count();
    }

    @Override
    public double getAverageRating() {
        List<Film> films = filmRepository.findAll();
        if (films.isEmpty()) {
            return 0.0;
        }
        
        double sum = 0.0;
        int count = 0;
        for (Film film : films) {
            if (film.getRating() != null) {
                sum += film.getRating();
                count++;
            }
        }
        
        return count > 0 ? sum / count : 0.0;
    }
}