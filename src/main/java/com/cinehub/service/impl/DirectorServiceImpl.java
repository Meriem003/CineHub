package com.cinehub.service.impl;

import com.cinehub.entity.Director;
import com.cinehub.entity.Film;
import com.cinehub.repository.DirectorRepository;
import com.cinehub.repository.FilmRepository;
import com.cinehub.service.DirectorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class DirectorServiceImpl implements DirectorService {

    @Autowired
    private DirectorRepository directorRepository;

    @Autowired
    private FilmRepository filmRepository;

    @Override
    public Director createDirector(Director director) {
        // Vérifier si un réalisateur avec le même nom existe déjà
        if (existsByFullName(director.getFirstName(), director.getLastName())) {
            throw new RuntimeException("Un réalisateur avec le nom " + director.getFirstName() + " " + director.getLastName() + " existe déjà");
        }
        
        return directorRepository.save(director);
    }

    @Override
    public Director updateDirector(Long id, Director director) {
        Director existingDirector = directorRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Réalisateur non trouvé avec l'ID: " + id));
        
        // Mettre à jour les champs
        existingDirector.setFirstName(director.getFirstName());
        existingDirector.setLastName(director.getLastName());
        existingDirector.setNationality(director.getNationality());
        existingDirector.setBirthDate(director.getBirthDate());
        existingDirector.setBiography(director.getBiography());
        
        return directorRepository.save(existingDirector);
    }

    @Override
    public void deleteDirector(Long id) {
        Director director = directorRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Réalisateur non trouvé avec l'ID: " + id));
        
        // Vérifier si le réalisateur a des films
        if (directorHasFilms(id)) {
            throw new RuntimeException("Impossible de supprimer le réalisateur car il a des films associés");
        }
        
        directorRepository.delete(director);
    }

    @Override
    public Optional<Director> getDirectorById(Long id) {
        return directorRepository.findById(id);
    }

    @Override
    public List<Director> getAllDirectors() {
        return directorRepository.findAll();
    }

    @Override
    public List<Director> searchDirectorsByName(String name) {
        return directorRepository.findByLastNameContainingIgnoreCase(name);
    }

    @Override
    public List<Director> getDirectorsByNationality(String nationality) {
        return directorRepository.findByNationality(nationality);
    }

    @Override
    public Optional<Director> getDirectorByFullName(String firstName, String lastName) {
        return directorRepository.findByFirstNameAndLastName(firstName, lastName);
    }



    @Override
    public boolean directorHasFilms(Long directorId) {
        return directorRepository.hasFilms(directorId);
    }

    @Override
    public boolean directorExists(Long id) {
        return directorRepository.existsById(id);
    }

    @Override
    public boolean existsByFullName(String firstName, String lastName) {
        return directorRepository.findByFirstNameAndLastName(firstName, lastName).isPresent();
    }

    @Override
    public long countDirectors() {
        return directorRepository.count();
    }
}