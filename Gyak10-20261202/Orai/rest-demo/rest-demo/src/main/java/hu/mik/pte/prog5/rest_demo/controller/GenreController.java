package hu.mik.pte.prog5.rest_demo.controller;

import hu.mik.pte.prog5.rest_demo.dto.GenreDto;
import hu.mik.pte.prog5.rest_demo.service.LibraryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/genres")
@Tag(name = "Genres", description = "Genres a book can belong to")
public class GenreController {

    private final LibraryService libraryService;

    public GenreController(LibraryService libraryService) {
        this.libraryService = libraryService;
    }

    @GetMapping
    @Operation(operationId = "listGenres", summary = "List all genres",
            description = "Genres are ordered by name.")
    public List<GenreDto> findAll() {
        return libraryService.findAllGenres().stream()
                .map(GenreDto::from)
                .toList();
    }
}
