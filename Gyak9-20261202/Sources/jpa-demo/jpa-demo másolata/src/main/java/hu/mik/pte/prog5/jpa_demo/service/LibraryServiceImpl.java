package hu.mik.pte.prog5.jpa_demo.service;

import hu.mik.pte.prog5.jpa_demo.model.Author;
import hu.mik.pte.prog5.jpa_demo.model.AuthorProfile;
import hu.mik.pte.prog5.jpa_demo.model.Book;
import hu.mik.pte.prog5.jpa_demo.model.Genre;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LibraryServiceImpl implements LibraryService {

    @Override
    public List<Author> findAllAuthors() {
        return List.of();
    }

    @Override
    public Author createAuthor(String name) {
        throw notImplemented();
    }

    @Override
    public void renameAuthor(long authorId, String name) {
        throw notImplemented();
    }

    @Override
    public void deleteAuthor(long authorId) {
        throw notImplemented();
    }

    @Override
    public long countBooksOfAuthor(long authorId) {
        throw notImplemented();
    }

    @Override
    public Optional<AuthorProfile> findProfileOfAuthor(long authorId) {
        return Optional.empty();
    }

    @Override
    public List<Book> findAllBooks() {
        return List.of();
    }

    @Override
    public List<Book> findBooksOfAuthor(long authorId) {
        return List.of();
    }

    @Override
    public Book createBook(String title, Integer publishedYear, long authorId, List<Long> genreIds) {
        throw notImplemented();
    }

    @Override
    public void deleteBook(long bookId) {
        throw notImplemented();
    }

    @Override
    public List<Genre> findAllGenres() {
        return List.of();
    }

    @Override
    public List<Genre> findGenresOfBook(long bookId) {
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

    private static UnsupportedOperationException notImplemented() {
        return new UnsupportedOperationException("Not implemented yet");
    }
}
