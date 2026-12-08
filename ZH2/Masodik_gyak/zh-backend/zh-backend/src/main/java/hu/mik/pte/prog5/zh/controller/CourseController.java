package hu.mik.pte.prog5.zh.controller;

import hu.mik.pte.prog5.zh.dto.CourseDTO;
import hu.mik.pte.prog5.zh.dto.SaveCourseDTO;
import hu.mik.pte.prog5.zh.dto.StudentDTO;
import hu.mik.pte.prog5.zh.service.CourseService;
import hu.mik.pte.prog5.zh.service.StudentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

//Ennek kiegészítése, vagy módosítása szükséges lehet, annak függvényében, hogy mi a választott technológia
@Tag(name="Courses", description = "Courses and enrolled students")
@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/api/courses")
public class CourseController {
    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping
    public List<CourseDTO> listAllCourses(){
        return this.courseService.listAllCourses();
    }

    @GetMapping("/{id}")
    @Operation(operationId = "loadCourse", summary = "Loads a course located by a given id")
    public CourseDTO loadCourse(@Parameter(description = "a lekért cucc id-ja!") @PathVariable Long id){
        return this.courseService.loadCourse(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public ResponseEntity<CourseDTO> createCourse(@Valid @RequestBody SaveCourseDTO dto){
        CourseDTO courseDTO = this.courseService.createCourse(dto);

        URI location = URI.create("/api/courses" + courseDTO.getId());

        return ResponseEntity.created(location).body(courseDTO);
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public CourseDTO editCourse(@PathVariable Long id, @Valid @RequestBody SaveCourseDTO dto){
        return this.courseService.updateCourse(id,dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteCourse(@PathVariable Long id){
        this.courseService.deleteCourse(id);
    }

    @GetMapping("{courseId}/students")
    public List<StudentDTO> listEnrolledStudents(@PathVariable Long courseId){
        return this.courseService.listEnrolledStudents(courseId);
    }

    @PutMapping("{courseId}/students/{studentId}")
    public void enrollStudent(@PathVariable Long studentId, @PathVariable Long courseId) {
        this.courseService.enrollStudent(studentId,courseId);
    }

    @DeleteMapping("{courseId}/students/{studentId}")
    public void dropStudent(@PathVariable Long studentId, @PathVariable Long courseId){
        this.courseService.dropStudent(studentId,studentId);
    }
}
