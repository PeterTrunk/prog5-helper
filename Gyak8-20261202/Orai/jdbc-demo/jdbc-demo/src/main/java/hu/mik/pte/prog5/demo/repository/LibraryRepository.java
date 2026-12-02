package hu.mik.pte.prog5.demo.repository;

import hu.mik.pte.prog5.demo.model.Author;
import hu.mik.pte.prog5.demo.model.AuthorProfile;
import hu.mik.pte.prog5.demo.model.Book;
import hu.mik.pte.prog5.demo.model.Genre;

import java.util.List;
import java.util.Optional;

public interface LibraryRepository {

    // Author
    List<Author> findAllAuthors();

    Optional<Author> findAuthorById(long id);

    Author insertAuthor(Author author);

    void updateAuthor(Author author);

    void deleteAuthor(long id);

    // Author 1-1 AuthorProfile
    Optional<AuthorProfile> findProfileByAuthorId(long authorId);

    // Author 1-N Book
    List<Book> findAllBooks();

    List<Book> findBooksByAuthorId(long authorId);

    void deleteBook(long id);

    // Book N-N Genre
    List<Genre> findAllGenres();

    List<Genre> findGenresByBookId(long bookId);

    void addGenreToBook(long bookId, long genreId);

    void removeGenreFromBook(long bookId, long genreId);

    // Transaction: book + its genres together
    Book insertBookWithGenres(Book book, List<Long> genreIds);

    Integer countBooksByAuthorId(Long id);
}
