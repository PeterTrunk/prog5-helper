package hu.mik.pte.prog5.zh.service;

import hu.mik.pte.prog5.zh.dto.SaveStudentDTO;
import hu.mik.pte.prog5.zh.dto.StudentDTO;

import java.util.List;

public interface StudentService {

    public List<StudentDTO> listAllStudents();
    public StudentDTO loadStudent(Long id);
    public StudentDTO createStudent(SaveStudentDTO dto);
    public StudentDTO updateStudent(Long id, SaveStudentDTO dto);
    public void deleteStudent(Long id);
}
