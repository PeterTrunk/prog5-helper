package hu.mik.pte.prog5.zh.controller;

import hu.mik.pte.prog5.zh.dto.CourseDTO;
import hu.mik.pte.prog5.zh.dto.SaveCourseDTO;
import hu.mik.pte.prog5.zh.dto.StudentDTO;
import hu.mik.pte.prog5.zh.service.CourseService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

//Ennek kiegészítése, vagy módosítása szükséges lehet, annak függvényében, hogy mi a választott technológia
@RestController
@RequestMapping("/api/courses")
@Tag(name = "Kurzusok", description = "Kurzusok kezelése meg ilyenek")
@CrossOrigin(origins = "http://localhost:4200")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping
    @Operation(operationId = "listAllCourses", summary = "Lekéri a kurzusokat")
    public List<CourseDTO> listAllCourses(){
        return this.courseService.listAllCourses();
    }

    @GetMapping("/{id}")
    public CourseDTO loadCourse(@PathVariable Long id){
        return this.courseService.loadCourse(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CourseDTO createCourse(@Valid @RequestBody SaveCourseDTO dto){
        return this.courseService.createCourse(dto);
    }

    @PutMapping("{id}")
    public CourseDTO editCourse(@PathVariable Long id, @Valid @RequestBody SaveCourseDTO dto){
        return this.courseService.updateCourse(id, dto);
    }

    @DeleteMapping("{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteCourse(@PathVariable Long id) {
        this.courseService.deleteCourse(id);
    }

    @GetMapping("/{courseId}/students")
    public List<StudentDTO> listEnrolledStudents(@PathVariable Long courseId) {
        return this.courseService.listEnrolledStudents(courseId);
    }

    @PostMapping("/{courseId}/students/{studentId}")
    @ResponseStatus(HttpStatus.CREATED)
    public void enrollStudent(@PathVariable Long studentId, @PathVariable Long courseId){
        this.courseService.enrollStudent(studentId, courseId);
    }

    @DeleteMapping("/{courseId}/students/{studentId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void dropStudent(@PathVariable Long studentId, @PathVariable Long courseId){
        this.courseService.dropStudent(studentId, courseId);
    }
}
