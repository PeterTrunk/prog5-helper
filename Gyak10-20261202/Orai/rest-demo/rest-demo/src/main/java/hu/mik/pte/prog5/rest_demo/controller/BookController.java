package hu.mik.pte.prog5.rest_demo.controller;

import hu.mik.pte.prog5.rest_demo.dto.AuthorDto;
import hu.mik.pte.prog5.rest_demo.dto.BookDetailsDto;
import hu.mik.pte.prog5.rest_demo.dto.BookDto;
import hu.mik.pte.prog5.rest_demo.dto.BookRequest;
import hu.mik.pte.prog5.rest_demo.dto.GenreDto;
import hu.mik.pte.prog5.rest_demo.model.Book;
import hu.mik.pte.prog5.rest_demo.service.LibraryService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.data.web.PagedModel;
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

@RestController
@RequestMapping("/api/books")
@Tag(name = "Books", description = "Books and their genres")
public class BookController {

    private final LibraryService libraryService;

    public BookController(LibraryService libraryService) {
        this.libraryService = libraryService;
    }

    @GetMapping
    @Operation(operationId = "listBooks", summary = "List books page by page")
    public PagedModel<BookDto> findAll(@ParameterObject @PageableDefault(size = 5, sort = "id") Pageable pageable) {
        return new PagedModel<>(libraryService.findBooks(pageable).map(BookDto::from));
    }

    @GetMapping("/{id}")
    @Operation(operationId = "getBook", summary = "Get a book",
            description = "Returns the book with its author and genres.")
    @ApiResponse(responseCode = "200", description = "Book found")
    @ApiResponse(responseCode = "404", description = "No book with this id",
            content = @Content(mediaType = "application/problem+json", schema = @Schema(implementation = ProblemDetail.class)))
    public BookDetailsDto findById(@Parameter(description = "Id of the book", example = "3") @PathVariable long id) {
        Book book = libraryService.findBook(id);
        AuthorDto author = AuthorDto.from(libraryService.findAuthor(book.getAuthor().getId()));
        List<GenreDto> genres = libraryService.findGenresOfBook(id).stream()
                .map(GenreDto::from)
                .toList();
        return new BookDetailsDto(book.getId(), book.getTitle(), book.getPublishedYear(), author, genres);
    }

    @PostMapping
    @Operation(operationId = "createBook", summary = "Create a book")
    @ApiResponse(responseCode = "201", description = "Book created")
    @ApiResponse(responseCode = "400", description = "Invalid book or unknown genre",
            content = @Content(mediaType = "application/problem+json", schema = @Schema(implementation = ProblemDetail.class)))
    @ApiResponse(responseCode = "404", description = "No author with this id",
            content = @Content(mediaType = "application/problem+json", schema = @Schema(implementation = ProblemDetail.class)))
    public ResponseEntity<BookDto> create(@Valid @RequestBody BookRequest request) {
        BookDto book = BookDto.from(libraryService.createBook(
                request.title(), request.publishedYear(), request.authorId(), request.genreIds()));
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(book.id())
                .toUri();
        return ResponseEntity.created(location).body(book);
    }

    @DeleteMapping("/{id}")
    @Operation(operationId = "deleteBook", summary = "Delete a book")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@Parameter(description = "Id of the book", example = "3") @PathVariable long id) {
        libraryService.deleteBook(id);
    }

    @PutMapping("/{id}/genres/{genreId}")
    @Operation(operationId = "addGenreToBook", summary = "Add a genre to a book")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void addGenre(@Parameter(description = "Id of the book", example = "3") @PathVariable long id,
                         @Parameter(description = "Id of the genre", example = "6") @PathVariable long genreId) {
        libraryService.addGenreToBook(id, genreId);
    }

    @DeleteMapping("/{id}/genres/{genreId}")
    @Operation(operationId = "removeGenreFromBook", summary = "Remove a genre from a book")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void removeGenre(@Parameter(description = "Id of the book", example = "3") @PathVariable long id,
                            @Parameter(description = "Id of the genre", example = "6") @PathVariable long genreId) {
        libraryService.removeGenreFromBook(id, genreId);
    }
}
