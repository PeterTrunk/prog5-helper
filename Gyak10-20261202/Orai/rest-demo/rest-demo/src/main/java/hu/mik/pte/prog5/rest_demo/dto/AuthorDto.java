package hu.mik.pte.prog5.rest_demo.dto;

import hu.mik.pte.prog5.rest_demo.model.Author;

public record AuthorDto(Long id, String name) {

    public static AuthorDto from(Author author) {
        return new AuthorDto(author.getId(), author.getName());
    }
}
