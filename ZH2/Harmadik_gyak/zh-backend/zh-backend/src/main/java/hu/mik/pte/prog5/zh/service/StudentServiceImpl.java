package hu.mik.pte.prog5.zh.service;

import hu.mik.pte.prog5.zh.dto.CourseDTO;
import hu.mik.pte.prog5.zh.dto.SaveStudentDTO;
import hu.mik.pte.prog5.zh.dto.StudentDTO;
import hu.mik.pte.prog5.zh.entity.Course;
import hu.mik.pte.prog5.zh.entity.Student;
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

    public StudentServiceImpl(StudentRepository studentRepository, ModelMapper modelMapper) {
        this.studentRepository = studentRepository;
        this.modelMapper = modelMapper;
    }

    @Override
    public List<StudentDTO> listAllStudents() {
        return this.studentRepository.findAll()
                .stream()
                .map(s -> this.modelMapper.map(s, StudentDTO.class))
                .toList();
    }

    @Override
    public StudentDTO loadStudent(Long id) {
        return this.modelMapper.map(this.getStudent(id), StudentDTO.class);
    }

    @Override
    @Transactional
    public StudentDTO createStudent(SaveStudentDTO dto) {
        Student student = this.modelMapper.map(dto, Student.class);
        Student saved = this.studentRepository.save(student);
        return this.modelMapper.map(saved, StudentDTO.class);
    }

    @Override
    @Transactional
    public StudentDTO updateStudent(Long id, SaveStudentDTO dto) {
        Student student = this.getStudent(id);
        this.modelMapper.map(dto, student);
        return this.modelMapper.map(this.studentRepository.save(student), StudentDTO.class);
    }

    @Override
    @Transactional
    public void deleteStudent(Long id) {
        Student student = this.getStudent(id);
        this.studentRepository.delete(student);
    }

    private Student getStudent(Long id){
        return this.studentRepository.findById(id).orElseThrow(() -> new RuntimeException("Van baj. " + id));
    }
}
