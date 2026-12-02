package hu.mik.pte.prog5.rest_demo.service;

import hu.mik.pte.prog5.rest_demo.model.Author;
import hu.mik.pte.prog5.rest_demo.model.AuthorProfile;
import hu.mik.pte.prog5.rest_demo.model.Book;
import hu.mik.pte.prog5.rest_demo.model.Genre;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface LibraryService {

    List<Author> findAllAuthors();

    Author findAuthor(long authorId);

    Author createAuthor(String name);

    void renameAuthor(long authorId, String name);

    void deleteAuthor(long authorId);

    long countBooksOfAuthor(long authorId);

    Optional<AuthorProfile> findProfileOfAuthor(long authorId);

    List<Book> findAllBooks();

    Page<Book> findBooks(Pageable pageable);

    Book findBook(long bookId);

    List<Book> findBooksOfAuthor(long authorId);

    Book createBook(String title, Integer publishedYear, long authorId, List<Long> genreIds);

    void deleteBook(long bookId);

    List<Genre> findAllGenres();

    List<Genre> findGenresOfBook(long bookId);

    void addGenreToBook(long bookId, long genreId);

    void removeGenreFromBook(long bookId, long genreId);
}
