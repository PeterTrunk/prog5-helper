package hu.mik.pte.prog5.rest_demo.service;

import hu.mik.pte.prog5.rest_demo.model.Author;
import hu.mik.pte.prog5.rest_demo.model.AuthorProfile;
import hu.mik.pte.prog5.rest_demo.model.Book;
import hu.mik.pte.prog5.rest_demo.model.Genre;
import hu.mik.pte.prog5.rest_demo.repository.AuthorProfileRepository;
import hu.mik.pte.prog5.rest_demo.repository.AuthorRepository;
import hu.mik.pte.prog5.rest_demo.repository.BookRepository;
import hu.mik.pte.prog5.rest_demo.repository.GenreRepository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.Set;

@Service
@Transactional(readOnly = true)
public class LibraryServiceImpl implements LibraryService {

    private final AuthorRepository authorRepository;
    private final AuthorProfileRepository authorProfileRepository;
    private final BookRepository bookRepository;
    private final GenreRepository genreRepository;

    public LibraryServiceImpl(AuthorRepository authorRepository,
                              AuthorProfileRepository authorProfileRepository,
                              BookRepository bookRepository,
                              GenreRepository genreRepository) {
        this.authorRepository = authorRepository;
        this.authorProfileRepository = authorProfileRepository;
        this.bookRepository = bookRepository;
        this.genreRepository = genreRepository;
    }

    @Override
    public List<Author> findAllAuthors() {
        return authorRepository.findAll(Sort.by("id"));
    }

    @Override
    public Author findAuthor(long authorId) {
        return getAuthor(authorId);
    }

    @Override
    @Transactional
    public Author createAuthor(String name) {
        return authorRepository.save(new Author(name));
    }

    @Override
    @Transactional
    public void renameAuthor(long authorId, String name) {
        Author author = getAuthor(authorId);
        author.setName(name);
    }

    @Override
    @Transactional
    public void deleteAuthor(long authorId) {
        authorProfileRepository.deleteById(authorId);
        authorRepository.delete(getAuthor(authorId));
    }

    @Override
    public long countBooksOfAuthor(long authorId) {
        return bookRepository.countByAuthorId(authorId);
    }

    @Override
    public Optional<AuthorProfile> findProfileOfAuthor(long authorId) {
        return authorProfileRepository.findById(authorId);
    }

    @Override
    public List<Book> findAllBooks() {
        return bookRepository.findAll(Sort.by("id"));
    }

    @Override
    public Page<Book> findBooks(Pageable pageable) {
        return bookRepository.findAll(pageable);
    }

    @Override
    public Book findBook(long bookId) {
        return getBook(bookId);
    }

    @Override
    public List<Book> findBooksOfAuthor(long authorId) {
        return bookRepository.findByAuthorIdOrderByPublishedYear(authorId);
    }

    @Override
    @Transactional
    public Book createBook(String title, Integer publishedYear, long authorId, List<Long> genreIds) {
        List<Genre> genres = genreRepository.findAllById(genreIds);
        if (genres.size() != Set.copyOf(genreIds).size()) {
            throw new IllegalArgumentException("Unknown genre in: " + genreIds);
        }
        var book = new Book(title, publishedYear, getAuthor(authorId));
        book.getGenres().addAll(genres);
        return bookRepository.save(book);
    }

    @Override
    @Transactional
    public void deleteBook(long bookId) {
        bookRepository.deleteById(bookId);
    }

    @Override
    public List<Genre> findAllGenres() {
        return genreRepository.findAll(Sort.by("name"));
    }

    @Override
    public List<Genre> findGenresOfBook(long bookId) {
        return genreRepository.findByBookId(bookId);
    }

    @Override
    @Transactional
    public void addGenreToBook(long bookId, long genreId) {
        getBook(bookId).getGenres().add(getGenre(genreId));
    }

    @Override
    @Transactional
    public void removeGenreFromBook(long bookId, long genreId) {
        getBook(bookId).getGenres().remove(getGenre(genreId));
    }

    private Author getAuthor(long authorId) {
        return authorRepository.findById(authorId)
                .orElseThrow(() -> new NotFoundException("Author not found: " + authorId));
    }

    private Book getBook(long bookId) {
        return bookRepository.findById(bookId)
                .orElseThrow(() -> new NotFoundException("Book not found: " + bookId));
    }

    private Genre getGenre(long genreId) {
        return genreRepository.findById(genreId)
                .orElseThrow(() -> new NotFoundException("Genre not found: " + genreId));
    }
}
