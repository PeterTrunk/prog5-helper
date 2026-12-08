package hu.mik.pte.prog5.zh.service;

import hu.mik.pte.prog5.zh.dto.CourseDTO;
import hu.mik.pte.prog5.zh.dto.SaveStudentDTO;
import hu.mik.pte.prog5.zh.dto.StudentDTO;
import hu.mik.pte.prog5.zh.entity.Course;
import hu.mik.pte.prog5.zh.entity.Student;
import hu.mik.pte.prog5.zh.exception.NotFoundException;
import hu.mik.pte.prog5.zh.repository.StudentRepository;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentServiceImpl implements StudentService{

    private final StudentRepository studentRepository;
    private final ModelMapper modelMapper;

    public StudentServiceImpl(StudentRepository studentRepository, ModelMapper modelMapper) {
        this.studentRepository = studentRepository;
        this.modelMapper = modelMapper;
    }

    @Override
    public List<StudentDTO> listAllStudents() {
        return this.studentRepository.findAll().stream().map(s -> this.modelMapper.map(s,StudentDTO.class)).toList();
    }

    @Override
    public StudentDTO loadStudent(Long id) {
        Student student = this.studentRepository.findById(id).orElseThrow(() -> new NotFoundException("van baj " + id));
        return modelMapper.map(student, StudentDTO.class);
    }

    @Override
    public StudentDTO createStudent(SaveStudentDTO dto) {
        Student student = this.modelMapper.map(dto, Student.class);
        student.setId(null);
        Student saved = this.studentRepository.save(student);
        return this.modelMapper.map(saved, StudentDTO.class);
    }

    @Override
    public StudentDTO updateStudent(Long id, SaveStudentDTO dto) {
        Student student = this.studentRepository.findById(id).orElseThrow(() -> new NotFoundException("van baj " + id));
        this.modelMapper.map(dto,student);
        student.setId(id);
        return this.modelMapper.map(this.studentRepository.save(student), StudentDTO.class);
    }

    @Override
    public void deleteStudent(Long id) {
        Student student = this.studentRepository.findById(id).orElseThrow(() -> new NotFoundException("van baj " + id));
        this.studentRepository.delete(student);
    }
}
