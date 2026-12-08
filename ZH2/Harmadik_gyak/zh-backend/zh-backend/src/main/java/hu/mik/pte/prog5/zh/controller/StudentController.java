package hu.mik.pte.prog5.zh.controller;

import hu.mik.pte.prog5.zh.dto.SaveStudentDTO;
import hu.mik.pte.prog5.zh.dto.StudentDTO;
import hu.mik.pte.prog5.zh.repository.StudentRepository;
import hu.mik.pte.prog5.zh.service.StudentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
@CrossOrigin(origins = "http://localhost:4200")
@Tag(name = "kurzusok", description = "valamiiii kurzus")
public class StudentController {

    private final StudentService studentService;
    private final ModelMapper modelMapper;

    public StudentController(StudentService studentService, ModelMapper modelMapper) {
        this.studentService = studentService;
        this.modelMapper = modelMapper;
    }

    @GetMapping
    @Operation(description = "valami leiras")
    public List<StudentDTO> listAllStudents(){
        return this.studentService.listAllStudents();
    }

    @GetMapping("/{id}")
    @Operation(description = "valami leiras")
    public StudentDTO loadStudent(@PathVariable Long id) {
        return this.studentService.loadStudent(id);
    }

    @PostMapping("/{id}")
    @Operation(description = "valami leiras")
    @ResponseStatus(HttpStatus.CREATED)
    public StudentDTO createStudent(@Valid @RequestBody StudentDTO dto){
        return this.studentService.createStudent(this.modelMapper.map(dto, SaveStudentDTO.class));
    }

    @PutMapping("/{id}")
    @Operation(description = "valami leiras")
    public StudentDTO editStudent( @PathVariable Long id,@Valid @RequestBody StudentDTO dto) {
        return this.studentService.updateStudent(id, this.modelMapper.map(dto, SaveStudentDTO.class));
    }

    @DeleteMapping("/{id}")
    @Operation(description = "valami leiras")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteStudent(@PathVariable Long id) {
        this.studentService.deleteStudent(id);
    }

}
