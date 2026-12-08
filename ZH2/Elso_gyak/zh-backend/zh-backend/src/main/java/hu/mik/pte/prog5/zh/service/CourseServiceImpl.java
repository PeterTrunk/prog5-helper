package hu.mik.pte.prog5.zh.service;

import hu.mik.pte.prog5.zh.dto.CourseDTO;
import hu.mik.pte.prog5.zh.dto.SaveCourseDTO;
import hu.mik.pte.prog5.zh.dto.StudentDTO;
import hu.mik.pte.prog5.zh.entity.Course;
import hu.mik.pte.prog5.zh.entity.Student;
import hu.mik.pte.prog5.zh.exception.NotFoundException;
import hu.mik.pte.prog5.zh.repository.CourseRepository;
import hu.mik.pte.prog5.zh.repository.StudentRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CourseServiceImpl implements CourseService {

    private final CourseRepository courseRepository;
    private final StudentRepository studentRepository;
    private final ModelMapper modelMapper;

    public CourseServiceImpl(CourseRepository courseRepository, ModelMapper modelMapper, StudentRepository studentRepository) {
        this.courseRepository = courseRepository;
        this.modelMapper = modelMapper;
        this.studentRepository = studentRepository;
    }

    @Override
    public List<CourseDTO> listAllCourses() {
        return courseRepository.findAll()
                               .stream()
                               .map(c -> modelMapper.map(c, CourseDTO.class))
                               .toList();
    }

    @Override
    public CourseDTO loadCourse(Long id) {
        Course course = this.courseRepository.findById(id).orElseThrow(() -> new NotFoundException("van baj " + id));
        return modelMapper.map(course, CourseDTO.class);
    }

    @Override
    public CourseDTO createCourse(SaveCourseDTO dto) {
        Course course = this.modelMapper.map(dto, Course.class);
        course.setArchived(false);
        course.setId(null);
        Course saved = this.courseRepository.save(course);
        return this.modelMapper.map(saved, CourseDTO.class);
    }

    @Override
    public CourseDTO updateCourse(Long id, SaveCourseDTO dto) {
        Course course = this.courseRepository.findById(id).orElseThrow(() -> new NotFoundException("van baj " + id));
        this.modelMapper.map(dto,course);
        course.setId(id);
        return this.modelMapper.map(this.courseRepository.save(course), CourseDTO.class);
    }

    @Override
    public void deleteCourse(Long id) {
        Course course = this.courseRepository.findById(id).orElseThrow(() -> new NotFoundException("van baj " + id));
        course.setArchived(true);
        this.courseRepository.save(course);
    }

    @Override
    public List<StudentDTO> listEnrolledStudent(Long courseId) {
        Course course = this.getCourse(courseId);
        return course.getStudents().stream().map(s -> this.modelMapper.map(s, StudentDTO.class)).toList();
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
        return this.courseRepository.findById(id).orElseThrow(() -> new NotFoundException("van baj"));
    }

    private Student getStudent(Long id){
        return this.studentRepository.findById(id).orElseThrow(() -> new NotFoundException("van baj"));
    }


}
