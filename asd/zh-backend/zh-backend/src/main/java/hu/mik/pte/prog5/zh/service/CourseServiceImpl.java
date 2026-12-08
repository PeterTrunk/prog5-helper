package hu.mik.pte.prog5.zh.service;

import hu.mik.pte.prog5.zh.dto.CourseDTO;
import hu.mik.pte.prog5.zh.dto.SaveCourseDTO;
import hu.mik.pte.prog5.zh.dto.StudentDTO;
import hu.mik.pte.prog5.zh.entity.Course;
import hu.mik.pte.prog5.zh.entity.Student;
import hu.mik.pte.prog5.zh.repository.CourseRepository;
import hu.mik.pte.prog5.zh.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class CourseServiceImpl implements CourseService{

    private final CourseRepository courseRepository;
    private final StudentRepository studentRepository;

    public CourseServiceImpl(CourseRepository courseRepository, StudentRepository studentRepository) {
        this.courseRepository = courseRepository;
        this.studentRepository = studentRepository;
    }

    @Override
    public List<CourseDTO> listAllCourses() {
        return this.courseRepository.getCourseByArchivedFalse()
                .stream()
                .map(CourseDTO::from)
                .toList();
    }

    @Override
    public CourseDTO loadCourse(Long id) {
        return CourseDTO.from(this.getCourse(id));
    }

    @Override
    @Transactional
    public CourseDTO createCourse(SaveCourseDTO dto) {
        Course course = new Course();
        course.setArchived(false);
        course.setName(dto.getName());
        Course saved = this.courseRepository.save(course);
        return CourseDTO.from(saved);
    }

    @Override
    @Transactional
    public CourseDTO updateCourse(Long id, SaveCourseDTO dto) {
        Course course = this.getCourse(id);
        course.setName(dto.getName());
        Course updated = this.courseRepository.save(course);
        return CourseDTO.from(updated);
    }

    @Override
    @Transactional
    public void deleteCourse(Long id) {
        Course course = this.getCourse(id);
        course.setArchived(true);
        this.courseRepository.save(course);
    }

    @Override
    public List<StudentDTO> listEnrolledStudents(Long courseId) {
        Course course = this.getCourse(courseId);
        return course.getStudents()
                .stream()
                .map(StudentDTO::from)
                .toList();
    }

    @Override
    @Transactional
    public void enrollStudent(Long studentId, Long courseId) {
        Course course = this.getCourse(courseId);
        Student student = this.getStudent(studentId);
        course.getStudents().add(student);
        this.courseRepository.save(course);
    }

    @Override
    @Transactional
    public void dropStudent(Long studentId, Long courseId) {
        Course course = this.getCourse(courseId);
        Student student = this.getStudent(studentId);
        course.getStudents().remove(student);
        this.courseRepository.save(course);
    }

    private Course getCourse(Long id){
        return this.courseRepository.findById(id).orElseThrow(()-> new NotFoundException("Hiba történt! Course: " + id));
    }

    private Student getStudent(Long id){
        return this.studentRepository.findById(id).orElseThrow(()-> new NotFoundException("Hiba történt! Student: " + id));
    }
}
