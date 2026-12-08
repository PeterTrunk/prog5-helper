package hu.mik.pte.prog5.zh.service;

import hu.mik.pte.prog5.zh.dto.CourseDTO;
import hu.mik.pte.prog5.zh.dto.SaveStudentDTO;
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
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final ModelMapper modelMapper;
    private final CourseRepository courseRepository;

    public StudentServiceImpl(StudentRepository studentRepository, ModelMapper modelMapper, CourseRepository courseRepository) {
        this.studentRepository = studentRepository;
        this.modelMapper = modelMapper;
        this.courseRepository = courseRepository;
    }

    @Override
    public List<StudentDTO> listAllStudents() {
        return this.studentRepository.findAll()
                .stream()
                .map(student -> this.modelMapper.map(student, StudentDTO.class))
                .toList();
    }

    @Override
    public StudentDTO loadStudent(Long id) {
        return this.modelMapper.map(this.getStudent(id),StudentDTO.class);
    }

    @Override
    @Transactional
    public StudentDTO createStudent(SaveStudentDTO dto) {
        Student student =  this.modelMapper.map(dto, Student.class);
        student = this.studentRepository.save(student);
        return this.modelMapper.map(student, StudentDTO.class);
    }

    @Override
    @Transactional
    public StudentDTO updateStudent(Long id, SaveStudentDTO dto) {
        Student student = this.getStudent(id);
        this.modelMapper.map(dto,student);
        Student updated = this.studentRepository.save(student);
        return this.modelMapper.map(updated, StudentDTO.class);
    }

    @Override
    @Transactional
    public void deleteStudent(Long id) {
        Student student = this.getStudent(id);

        for (Course course : this.courseRepository.findDistinctByStudents_Id(id)) {
            course.getStudents().remove(student);
        }

        this.studentRepository.delete(student);
    }

    private Student getStudent(Long id){
        return this.studentRepository
                .findById(id)
                .orElseThrow(() -> new NotFoundException("Vna baj "+ id));
    }
}
