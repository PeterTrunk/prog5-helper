package hu.mik.pte.prog5.rest_demo.repository;

import hu.mik.pte.prog5.rest_demo.model.Author;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AuthorRepository extends JpaRepository<Author, Long> {
}
