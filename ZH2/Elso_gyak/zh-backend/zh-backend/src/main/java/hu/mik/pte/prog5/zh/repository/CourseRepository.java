package hu.mik.pte.prog5.zh.repository;

import hu.mik.pte.prog5.zh.entity.Course;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CourseRepository extends JpaRepository<Course, Long> {
    /*
    @Override
    @EntityGraph(attributePaths = "Course")
    List<Course> findAll(Sort sort);

    Course findCourseById(long courseId); */

    List<Course> findByArchivedFalse();

}
