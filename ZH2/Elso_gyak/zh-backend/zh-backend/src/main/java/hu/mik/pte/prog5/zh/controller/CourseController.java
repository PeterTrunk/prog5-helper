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


@Tag(name = "Courses",
     description = "Kezeld a kurzusokat!")
@RestController
@CrossOrigin(origins = "http://localhost:4200")
@RequestMapping("/api/courses")
public class CourseController {

    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @Operation(summary = "Lekér minden kurzust.", description = "Lekér minden kurzust de még több leírás.")
    @GetMapping
    public List<CourseDTO> listAllCourses(){
        return this.courseService.listAllCourses();
    }

    @GetMapping("/{id}")
    public CourseDTO loadCourse(@PathVariable Long id){
        return this.courseService.loadCourse(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CourseDTO createCourse(@RequestBody @Valid SaveCourseDTO dto){
        return this.courseService.createCourse(dto);
    }

    @PutMapping("/{id}")
    public CourseDTO editCourse(@PathVariable Long id, @RequestBody @Valid SaveCourseDTO dto){
        return this.courseService.updateCourse(id,dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteCourse(@PathVariable Long id){
        this.courseService.deleteCourse(id);
    }

    @GetMapping("/{courseId}/students")
    public List<StudentDTO> listEnrolledStudents(Long courseId){
        return this.courseService.listEnrolledStudent(courseId);
    }

    @PutMapping("/{courseId}/students/{studentId}")
    @ResponseStatus(HttpStatus.OK)
    public void enrollStudent( Long studentId, Long courseId){
        this.courseService.enrollStudent(studentId, courseId);
    } //api/courses/[courseId]/students/[studentId]

    @DeleteMapping
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void dropStudent(Long studentId, Long courseId){
        this.courseService.dropStudent(studentId, courseId);
    }//api/courses/[courseId]/students/[studentId]


}
