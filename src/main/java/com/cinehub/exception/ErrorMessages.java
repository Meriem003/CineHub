package com.cinehub.exception;

public class ErrorMessages {
    public static final String FILM_NOT_FOUND = "Film non trouvé avec l'ID: ";
    public static final String DIRECTOR_NOT_FOUND = "Réalisateur non trouvé avec l'ID: ";
    public static final String CATEGORY_NOT_FOUND = "Catégorie non trouvée avec l'ID: ";
    public static final String DIRECTOR_HAS_FILMS = "Impossible de supprimer le réalisateur car il a des films associés";
    public static final String CATEGORY_HAS_FILMS = "Impossible de supprimer la catégorie car elle a des films associés";
    public static final String CATEGORY_NAME_EXISTS = "Une catégorie avec ce nom existe déjà";
    public static final String DIRECTOR_EXISTS = "Un réalisateur avec ce nom existe déjà";
    public static final String FILM_DIRECTOR_REQUIRED = "Le réalisateur est obligatoire";
    public static final String FILM_CATEGORY_REQUIRED = "La catégorie est obligatoire";
}
