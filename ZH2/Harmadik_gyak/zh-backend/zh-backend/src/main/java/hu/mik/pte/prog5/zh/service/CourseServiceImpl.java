package hu.mik.pte.prog5.zh.service;

import hu.mik.pte.prog5.zh.dto.CourseDTO;
import hu.mik.pte.prog5.zh.dto.SaveCourseDTO;
import hu.mik.pte.prog5.zh.dto.StudentDTO;
import hu.mik.pte.prog5.zh.entity.Course;
import hu.mik.pte.prog5.zh.entity.Student;
import hu.mik.pte.prog5.zh.repository.CourseRepository;
import hu.mik.pte.prog5.zh.repository.StudentRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class CourseServiceImpl implements CourseService {

    private final CourseRepository courseRepository;
    private final ModelMapper modelMapper;
    private final StudentRepository studentRepository;

    public CourseServiceImpl(CourseRepository courseRepository, ModelMapper modelMapper, StudentRepository studentRepository) {
        this.courseRepository = courseRepository;
        this.modelMapper = modelMapper;
        this.studentRepository = studentRepository;
    }

    @Override
    public List<CourseDTO> listAllCourses() {
        return this.courseRepository.findByArchivedFalse()
                .stream()
                .map(c -> this.modelMapper.map(c, CourseDTO.class))
                .toList();
    }

    @Override
    public CourseDTO loadCourse(Long id) {
        Course course = this.getCourse(id);
        return this.modelMapper.map(course, CourseDTO.class);
    }

    @Override
    @Transactional
    public CourseDTO createCourse(SaveCourseDTO dto) {
        Course course = this.modelMapper.map(dto, Course.class);
        course.setArchived(false);
        Course saved = this.courseRepository.save(course);
        return this.modelMapper.map(saved, CourseDTO.class);
    }

    @Override
    @Transactional
    public CourseDTO updateCourse(Long id, SaveCourseDTO dto) {
        Course course = this.getCourse(id);
        this.modelMapper.map(dto, Course.class);
        return this.modelMapper.map(this.courseRepository.save(course), CourseDTO.class);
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
        return course.getStudentSet()
                .stream()
                .map(student ->  this.modelMapper.map(student, StudentDTO.class))
                .toList();
    }

    @Override
    @Transactional
    public void enrollStudent(Long studentId, Long courseId) {
        Course course = this.getCourse(courseId);
        Student student = this.getStudent(studentId);
        course.getStudentSet().add(student);
        this.courseRepository.save(course);
    }

    @Override
    public void dropStudent(Long studentId, Long courseId) {
        Course course = this.getCourse(courseId);
        Student student = this.getStudent(studentId);
        course.getStudentSet().remove(student);
        this.courseRepository.save(course);
    }

    private Course getCourse(Long id){
        return this.courseRepository.findById(id).orElseThrow(() -> new RuntimeException("Van baj. " + id));
    }

    private Student getStudent(Long id){
        return this.studentRepository.findById(id).orElseThrow(() -> new RuntimeException("Van baj. " + id));
    }
}
