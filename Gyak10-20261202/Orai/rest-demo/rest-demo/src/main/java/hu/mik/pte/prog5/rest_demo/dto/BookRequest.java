package hu.mik.pte.prog5.rest_demo.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.util.List;

public record BookRequest(
        @Schema(description = "Title of the book", example = "The Silmarillion")
        @NotBlank @Size(max = 200) String title,
        @Schema(description = "Year of the first publication", example = "1977")
        Integer publishedYear,
        @Schema(description = "Id of an existing author", example = "1")
        @NotNull Long authorId,
        @Schema(description = "Ids of existing genres", example = "[1]")
        @NotNull List<Long> genreIds) {
}
