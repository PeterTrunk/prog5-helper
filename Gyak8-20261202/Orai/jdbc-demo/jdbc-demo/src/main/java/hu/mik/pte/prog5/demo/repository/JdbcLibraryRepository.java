package hu.mik.pte.prog5.demo.repository;

import hu.mik.pte.prog5.demo.model.Author;
import hu.mik.pte.prog5.demo.model.AuthorProfile;
import hu.mik.pte.prog5.demo.model.Book;
import hu.mik.pte.prog5.demo.model.Genre;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.core.namedparam.BeanPropertySqlParameterSource;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.jdbc.core.simple.SimpleJdbcCall;
import org.springframework.jdbc.core.simple.SimpleJdbcInsert;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.transaction.support.ResourceTransactionManager;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@Repository
public class JdbcLibraryRepository implements LibraryRepository {

    private final DataSource dataSource;

    private final JdbcTemplate jdbcTemplate;
    private final NamedParameterJdbcTemplate namedParameterJdbcTemplate;

    private final SimpleJdbcInsert authorInsert;
    private final SimpleJdbcInsert bookInsert;
    private final SimpleJdbcCall bookCountCall;

    public JdbcLibraryRepository(DataSource dataSource, JdbcTemplate jdbcTemplate, NamedParameterJdbcTemplate namedParameterJdbcTemplate) {
        this.dataSource = dataSource;
        this.jdbcTemplate = jdbcTemplate;
        this.namedParameterJdbcTemplate = namedParameterJdbcTemplate;
        this.authorInsert = new SimpleJdbcInsert(jdbcTemplate).withTableName("author")
                .usingGeneratedKeyColumns("id");
        this.bookInsert = new SimpleJdbcInsert(jdbcTemplate).withTableName("book")
                .usingGeneratedKeyColumns("id");
        this.bookCountCall = new SimpleJdbcCall(jdbcTemplate)
                .withFunctionName("book_count");
    }

    private static final RowMapper<Book> BOOK_MAPPER = (rs, rowNum) -> new Book(
            rs.getLong("id"),
            rs.getString("title"),
            rs.getObject("published_year", Integer.class),
            rs.getLong("author_id")
    );

    private static final RowMapper<Genre> GENRE_MAPPER = (rs, rowNum) -> new Genre(
            rs.getLong("id"),
            rs.getString("name")
    );
    private static final RowMapper<AuthorProfile> PROFILE_MAPPER =
            (rs, rowNum) -> new AuthorProfile(
                    rs.getLong("author_id"),
                    rs.getString("bio"),
                    rs.getString("website")
            );


    @Override
    public List<Author> findAllAuthors() {
        String sql = "select id, name from author order by id";
        try {
            Connection connection = dataSource.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql);
            ResultSet resultSet = statement.executeQuery();
            List<Author> authors = new ArrayList<>();
            while (resultSet.next()) {
                authors.add(
                        new Author(
                                resultSet.getLong("id"),
                                resultSet.getString("name"))
                );
            }
            return authors;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Optional<Author> findAuthorById(long id) {
        String sql = "select id,name from author where id = ?";
        try {
            Connection connection = dataSource.getConnection();
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setLong(1, id);
            try (ResultSet resultSet = statement.executeQuery()) {
                if (resultSet.next()) {
                    return Optional.of(
                            new Author(
                                    resultSet.getLong("id"),
                                    resultSet.getString("name")
                            )
                    );
                }
                return Optional.empty();
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public Author insertAuthor(Author author) {
        Number id = this.authorInsert.executeAndReturnKey(Map.of("name", author.name()));
        return new Author(id.longValue(), author.name());
    }

    @Override
    public void updateAuthor(Author author) {
        int rows = this.namedParameterJdbcTemplate.update("update author set name = :name where id = :id",
                new BeanPropertySqlParameterSource(author));
        if (rows == 0) {
            throw new IllegalStateException("No author with id " + author.id());
        }
    }

    @Override
    public void deleteAuthor(long id) {
        this.jdbcTemplate.update("delete from author where id = ?", id);
    }

    @Override
    public Optional<AuthorProfile> findProfileByAuthorId(long authorId) {
        try {
            return Optional.ofNullable(this.jdbcTemplate.queryForObject(
                    "select author_id, bio, website from author_profile where author_id = ?",
                    PROFILE_MAPPER,
                    authorId
            ));
        } catch (DataAccessException e) {
            return Optional.empty();
        }
    }

    @Override
    public List<Book> findAllBooks() {
        return this.jdbcTemplate.query("select id, title, published_year, author_id from book order by id", BOOK_MAPPER);
    }

    @Override
    public List<Book> findBooksByAuthorId(long authorId) {
        return this.jdbcTemplate.query(
                "select id, title, published_year, author_id from book where author_id = ? order by published_year",
                BOOK_MAPPER,
                authorId);
    }

    @Override
    public void deleteBook(long id) {
        this.jdbcTemplate.update("delete from book where id = ?", id);
    }

    @Override
    public List<Genre> findAllGenres() {
        return this.jdbcTemplate.query("select id, name from genre order by name", GENRE_MAPPER);
    }

    @Override
    public List<Genre> findGenresByBookId(long bookId) {
        return this.jdbcTemplate.query("""
                        select g.id, g.name
                        from genre g
                        join book_genre bg on bg.genre_id = g.id
                        where bg.book_id = ?
                        order by g.name""",
                GENRE_MAPPER, bookId);
    }

    @Override
    public void addGenreToBook(long bookId, long genreId) {
        this.namedParameterJdbcTemplate.update("insert into book_genre(book_id, genre_id) values(:bookId, :genreId)"
                , new MapSqlParameterSource()
                        .addValue("genreId", genreId)
                        .addValue("bookId", bookId)
        );
    }

    @Override
    public void removeGenreFromBook(long bookId, long genreId) {
        this.jdbcTemplate.update("delete from book_genre where book_id= ? and genre_id = ?", bookId, genreId);
    }

    @Override
    @Transactional
    public Book insertBookWithGenres(Book book, List<Long> genreIds) {
        long bookId =this.bookInsert.executeAndReturnKey(new BeanPropertySqlParameterSource(book)).longValue();
        for (Long genreId : genreIds){
            addGenreToBook(bookId, genreId);
            if(book.title().contains("fail")){
                throw new IllegalStateException("Trigger fail");
            }
        }
        return new Book(bookId,book.title(),book.publishedYear(),book.authorId());
    }

    @Override
    public Integer countBooksByAuthorId(Long id) {
        Integer count = this.bookCountCall.executeFunction(Integer.class,Map.of("p_author_id", id));
        return count == null ? 0 : count;
    }

    private static UnsupportedOperationException notImplemented() {
        return new UnsupportedOperationException("Not implemented yet");
    }
}
