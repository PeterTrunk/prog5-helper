package hu.mik.pte.prog5.zh.service;

import hu.mik.pte.prog5.zh.dto.CourseDTO;
import hu.mik.pte.prog5.zh.dto.SaveStudentDTO;
import hu.mik.pte.prog5.zh.dto.StudentDTO;
import hu.mik.pte.prog5.zh.entity.Course;
import hu.mik.pte.prog5.zh.entity.Student;
import hu.mik.pte.prog5.zh.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class StudentServiceImpl implements StudentService{

    private final StudentRepository studentRepository;

    public StudentServiceImpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    public List<StudentDTO> listAllStudents() {
        return this.studentRepository.findAll()
                .stream()
                .map(StudentDTO::from)
                .toList();
    }

    @Override
    public StudentDTO loadStudent(Long id) {
        return StudentDTO.from(this.getStudent(id));
    }

    @Override
    @Transactional
    public StudentDTO createStudent(SaveStudentDTO dto) {
        Student student = new Student();
        student.setEmail(dto.getEmail());
        student.setName(dto.getName());
        Student saved = this.studentRepository.save(student);
        return StudentDTO.from(saved);
    }

    @Override
    @Transactional
    public StudentDTO updateStudent(Long id, SaveStudentDTO dto) {
        Student student = this.getStudent(id);
        student.setEmail(dto.getEmail());
        student.setName(dto.getName());
        Student updated = this.studentRepository.save(student);
        return StudentDTO.from(updated);
    }

    @Override
    @Transactional
    public void deleteStudent(Long id) {
        Student student = this.getStudent(id);
        this.studentRepository.delete(student);
    }

    private Student getStudent(Long id){
        return this.studentRepository.findById(id).orElseThrow(() -> new NotFoundException("Hiba történt! Student: " + id));
    }
}
