package hu.mik.pte.prog5.zh.service;

//import lombok.RequiredArgsConstructor;
import hu.mik.pte.prog5.zh.dto.CourseDTO;
import hu.mik.pte.prog5.zh.dto.SaveCourseDTO;
import hu.mik.pte.prog5.zh.dto.StudentDTO;
import org.springframework.stereotype.Service;

import java.util.List;

public interface CourseService {

    public List<CourseDTO> listAllCourses();
    public CourseDTO loadCourse(Long id);
    public CourseDTO createCourse(SaveCourseDTO dto);
    public CourseDTO updateCourse(Long id, SaveCourseDTO dto);
    public void deleteCourse(Long id);

    public List<StudentDTO> listEnrolledStudent(Long courseId);
    public void enrollStudent(Long studentId, Long courseId);
    public void dropStudent(Long studentId, Long courseId);

}
