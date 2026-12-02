package hu.mik.pte.prog5.rest_demo.dto;

import hu.mik.pte.prog5.rest_demo.model.Genre;

public record GenreDto(Long id, String name) {

    public static GenreDto from(Genre genre) {
        return new GenreDto(genre.getId(), genre.getName());
    }
}
