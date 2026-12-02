package hu.mik.pte.prog5.rest_demo.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record AuthorRequest(
        @Schema(description = "Full name of the author", example = "Ursula K. Le Guin")
        @NotBlank @Size(max = 100) String name) {
}
