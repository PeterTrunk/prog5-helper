package hu.mik.pte.prog5.demo.repository;

import hu.mik.pte.prog5.demo.model.Author;
import hu.mik.pte.prog5.demo.model.AuthorProfile;
import hu.mik.pte.prog5.demo.model.Book;
import hu.mik.pte.prog5.demo.model.Genre;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

// Implemented during the lesson
@Repository
public class JdbcLibraryRepository implements LibraryRepository {

    @Override
    public List<Author> findAllAuthors() {
        return List.of();
    }

    @Override
    public Optional<Author> findAuthorById(long id) {
        return Optional.empty();
    }

    @Override
    public Author insertAuthor(Author author) {
        throw notImplemented();
    }

    @Override
    public void updateAuthor(Author author) {
        throw notImplemented();
    }

    @Override
    public void deleteAuthor(long id) {
        throw notImplemented();
    }

    @Override
    public Optional<AuthorProfile> findProfileByAuthorId(long authorId) {
        return Optional.empty();
    }

    @Override
    public List<Book> findAllBooks() {
        return List.of();
    }

    @Override
    public List<Book> findBooksByAuthorId(long authorId) {
        return List.of();
    }

    @Override
    public void deleteBook(long id) {
        throw notImplemented();
    }

    @Override
    public List<Genre> findAllGenres() {
        return List.of();
    }

    @Override
    public List<Genre> findGenresByBookId(long bookId) {
        return List.of();
    }

    @Override
    public void addGenreToBook(long bookId, long genreId) {
        throw notImplemented();
    }

    @Override
    public void removeGenreFromBook(long bookId, long genreId) {
        throw notImplemented();
    }

    @Override
    public Book insertBookWithGenres(Book book, List<Long> genreIds) {
        throw notImplemented();
    }

    private static UnsupportedOperationException notImplemented() {
        return new UnsupportedOperationException("Not implemented yet");
    }
}
