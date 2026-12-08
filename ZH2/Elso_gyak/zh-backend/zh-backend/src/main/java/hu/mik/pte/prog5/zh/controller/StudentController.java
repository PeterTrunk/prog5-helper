package hu.mik.pte.prog5.zh.controller;

import hu.mik.pte.prog5.zh.dto.SaveStudentDTO;
import hu.mik.pte.prog5.zh.dto.StudentDTO;
import hu.mik.pte.prog5.zh.service.StudentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@Tag(name = "Students",
     description = "Kezeld a tanulókat!")
@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService studentService;
    private final ModelMapper modelMapper;

    public StudentController(StudentService studentService, ModelMapper modelMapper) {
        this.studentService = studentService;
        this.modelMapper = modelMapper;
    }

    @Operation(summary = "Lekér minden tanulót.", description = "Lekér minden tanulót de még több.")
    @GetMapping
    public List<StudentDTO> listAllStudents() {
        return this.studentService.listAllStudents();
    }

    @GetMapping("/{id}")
    public StudentDTO loadStudent(@PathVariable Long id) {
        return this.studentService.loadStudent(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public StudentDTO createStudent(@RequestBody @Valid StudentDTO dto) {
        return this.studentService.createStudent(this.modelMapper.map(dto, SaveStudentDTO.class) );
    }

    @PutMapping("/{id}")
    public StudentDTO editStudent(@PathVariable Long id, @RequestBody @Valid StudentDTO dto) {
        return this.studentService.updateStudent(id, this.modelMapper.map(dto, SaveStudentDTO.class));
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteStudent(@PathVariable Long id) {
        this.studentService.deleteStudent(id);
    }



}
