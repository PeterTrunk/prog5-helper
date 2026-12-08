package hu.mik.pte.prog5.zh.dto;

import hu.mik.pte.prog5.zh.entity.Course;

public class CourseDTO {
    private Long id;
    private String name;

    public static CourseDTO from(Course course) {
        CourseDTO dto = new CourseDTO();
        dto.id = course.getId();
        dto.name = course.getName();;
        return dto;
    }

    public Long getId() {
        return this.id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
