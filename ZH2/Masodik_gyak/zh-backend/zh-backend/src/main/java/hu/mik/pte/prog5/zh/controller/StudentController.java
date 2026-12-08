package hu.mik.pte.prog5.zh.controller;

import hu.mik.pte.prog5.zh.dto.CourseDTO;
import hu.mik.pte.prog5.zh.dto.SaveCourseDTO;
import hu.mik.pte.prog5.zh.dto.SaveStudentDTO;
import hu.mik.pte.prog5.zh.dto.StudentDTO;
import hu.mik.pte.prog5.zh.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping
    public List<StudentDTO> listAllStudents(){
        return this.studentService.listAllStudents();
    }

    @GetMapping("/{id}")
    public StudentDTO loadStudent(@PathVariable Long id){
        return this.studentService.loadStudent(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<StudentDTO> createStudent(@Valid @RequestBody SaveStudentDTO dto){
        StudentDTO studentDTO = this.studentService.createStudent(dto);

        URI location = URI.create("/api/students" + studentDTO.getId());

        return ResponseEntity.created(location).body(studentDTO);
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public StudentDTO editStudent(@PathVariable Long id, @Valid @RequestBody SaveStudentDTO dto) {
        return this.studentService.updateStudent(id,dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteStudent(@PathVariable Long id){
        this.studentService.deleteStudent(id);
    }

}
