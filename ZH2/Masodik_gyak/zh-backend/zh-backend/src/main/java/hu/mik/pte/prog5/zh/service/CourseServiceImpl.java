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
public class CourseServiceImpl implements CourseService{

    private final CourseRepository courseRepository;
    private final StudentRepository studentRepository;
    private final ModelMapper modelMapper;

    public CourseServiceImpl(CourseRepository courseRepository, StudentRepository studentRepository, ModelMapper modelMapper) {
        this.courseRepository = courseRepository;
        this.studentRepository = studentRepository;
        this.modelMapper = modelMapper;
    }

    @Override
    public List<CourseDTO> listAllCourses() {
        return this.courseRepository
                .findByArchivedFalse()
                .stream()
                .map(course -> this.modelMapper.map(course, CourseDTO.class))
                .toList();
    }

    @Override
    public CourseDTO loadCourse(Long id) {
        return this.modelMapper.map(this.getCourse(id), CourseDTO.class);
    }

    @Override
    @Transactional
    public CourseDTO createCourse(SaveCourseDTO dto) {
        Course course =  this.modelMapper.map(dto, Course.class);
        course = this.courseRepository.save(course);
        return this.modelMapper.map(course, CourseDTO.class);
    }

    @Override
    @Transactional
    public CourseDTO updateCourse(Long id, SaveCourseDTO dto) {
        Course course = this.getCourse(id);
        this.modelMapper.map(dto,course);
        Course updated = this.courseRepository.save(course);
        return this.modelMapper.map(updated, CourseDTO.class);
    }

    @Override
    @Transactional
    public void deleteCourse(Long id) {
        Course course = this.getCourse(id);
        course.setArchived(true);

    }

    @Override
    public List<StudentDTO> listEnrolledStudents(Long courseId) {
        Course course = this.getCourse(courseId);
        return course.getStudents()
                .stream()
                .map(student -> this.modelMapper.map(student,StudentDTO.class))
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
        return this.courseRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Vna baj " + id));
    }

    private Student getStudent(Long id){
        return this.studentRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Vna baj " + id));
    }
}
