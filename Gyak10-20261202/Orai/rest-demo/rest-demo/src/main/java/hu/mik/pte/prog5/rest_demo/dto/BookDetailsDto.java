package hu.mik.pte.prog5.rest_demo.dto;

import java.util.List;

public record BookDetailsDto(Long id, String title, Integer publishedYear, AuthorDto author, List<GenreDto> genres) {
}
