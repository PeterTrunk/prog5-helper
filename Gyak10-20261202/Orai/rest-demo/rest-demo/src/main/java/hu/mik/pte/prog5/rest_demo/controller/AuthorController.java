package hu.mik.pte.prog5.rest_demo.controller;

import hu.mik.pte.prog5.rest_demo.dto.AuthorDetailsDto;
import hu.mik.pte.prog5.rest_demo.dto.AuthorDto;
import hu.mik.pte.prog5.rest_demo.dto.AuthorRequest;
import hu.mik.pte.prog5.rest_demo.dto.BookDto;
import hu.mik.pte.prog5.rest_demo.model.Author;
import hu.mik.pte.prog5.rest_demo.model.AuthorProfile;
import hu.mik.pte.prog5.rest_demo.service.LibraryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/authors")
@Tag(name = "Authors", description = "Authors of the library")
public class AuthorController {

    private final LibraryService libraryService;

    public AuthorController(LibraryService libraryService) {
        this.libraryService = libraryService;
    }

    @GetMapping
    @Operation(operationId = "listAuthors", summary = "List all authors")
    public List<AuthorDto> findAll() {
        return libraryService.findAllAuthors().stream()
                .map(AuthorDto::from)
                .toList();
    }

    @GetMapping("/{id}")
    @Operation(operationId = "getAuthor", summary = "Get an author",
            description = "Returns the author with the profile and the number of books.")
    @ApiResponse(responseCode = "200", description = "Author found")
    @ApiResponse(responseCode = "404", description = "No author with this id",
            content = @Content(mediaType = "application/problem+json", schema = @Schema(implementation = ProblemDetail.class)))
    public AuthorDetailsDto findById(@Parameter(description = "Id of the author", example = "1") @PathVariable long id) {
        Author author = libraryService.findAuthor(id);
        Optional<AuthorProfile> profile = libraryService.findProfileOfAuthor(id);
        return new AuthorDetailsDto(
                author.getId(),
                author.getName(),
                profile.map(AuthorProfile::getBio).orElse(null),
                profile.map(AuthorProfile::getWebsite).orElse(null),
                libraryService.countBooksOfAuthor(id));
    }

    @GetMapping("/{id}/books")
    @Operation(operationId = "listBooksOfAuthor", summary = "List books of an author",
            description = "Books are ordered by publication year.")
    public List<BookDto> findBooks(@Parameter(description = "Id of the author", example = "1") @PathVariable long id) {
        return libraryService.findBooksOfAuthor(id).stream()
                .map(BookDto::from)
                .toList();
    }

    @PostMapping
    @Operation(operationId = "createAuthor", summary = "Create an author")
    @ApiResponse(responseCode = "201", description = "Author created")
    @ApiResponse(responseCode = "400", description = "Invalid author",
            content = @Content(mediaType = "application/problem+json", schema = @Schema(implementation = ProblemDetail.class)))
    public ResponseEntity<AuthorDto> create(@Valid @RequestBody AuthorRequest request) {
        AuthorDto author = AuthorDto.from(libraryService.createAuthor(request.name()));
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(author.id())
                .toUri();
        return ResponseEntity.created(location).body(author);
    }

    @PutMapping("/{id}")
    @Operation(operationId = "renameAuthor", summary = "Rename an author")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void rename(@Parameter(description = "Id of the author", example = "1") @PathVariable long id, @Valid @RequestBody AuthorRequest request) {
        libraryService.renameAuthor(id, request.name());
    }

    @DeleteMapping("/{id}")
    @Operation(operationId = "deleteAuthor", summary = "Delete an author",
            description = "Deletes the author together with all of their books.")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@Parameter(description = "Id of the author", example = "1") @PathVariable long id) {
        libraryService.deleteAuthor(id);
    }
}
