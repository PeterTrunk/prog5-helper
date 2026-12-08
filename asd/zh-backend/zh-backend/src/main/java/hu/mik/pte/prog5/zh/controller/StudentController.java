package hu.mik.pte.prog5.zh.controller;

import hu.mik.pte.prog5.zh.dto.SaveCourseDTO;
import hu.mik.pte.prog5.zh.dto.SaveStudentDTO;
import hu.mik.pte.prog5.zh.dto.StudentDTO;
import hu.mik.pte.prog5.zh.repository.StudentRepository;
import hu.mik.pte.prog5.zh.service.StudentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
@Tag(name = "Hallgatók", description = "Hallgatók kezelése meg ilyenek")
@CrossOrigin(origins = "http://localhost:4200")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping
    @Operation(operationId = "listAllStudents", summary = "listázza hallgatókat")
    public List<StudentDTO> listAllStudents(){
        return this.studentService.listAllStudents();
    }

    @GetMapping("{id}")
    public StudentDTO loadStudent(@PathVariable Long id){
        return this.studentService.loadStudent(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public StudentDTO createStudent(@Valid @RequestBody SaveStudentDTO dto) {
        return this.studentService.createStudent(dto);
    }

    @PutMapping("{id}")
    public StudentDTO editStudent(@PathVariable Long id, @Valid @RequestBody SaveStudentDTO dto) {
        return this.studentService.updateStudent(id, dto);
    }

    @DeleteMapping("{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteStudent(@PathVariable Long id){
        this.studentService.deleteStudent(id);
    }
}
