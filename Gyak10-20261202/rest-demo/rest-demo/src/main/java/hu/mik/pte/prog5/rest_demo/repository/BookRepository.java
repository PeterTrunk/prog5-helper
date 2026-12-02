package hu.mik.pte.prog5.rest_demo.repository;

import hu.mik.pte.prog5.rest_demo.model.Book;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BookRepository extends JpaRepository<Book, Long> {

    long countByAuthorId(long authorId);

    List<Book> findByAuthorIdOrderByPublishedYear(long authorId);

    @Override
    @EntityGraph(attributePaths = "author")
    List<Book> findAll(Sort sort);
}
