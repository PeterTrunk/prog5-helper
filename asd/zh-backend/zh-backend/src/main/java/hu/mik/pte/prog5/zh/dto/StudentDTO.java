package hu.mik.pte.prog5.zh.dto;

import hu.mik.pte.prog5.zh.entity.Course;
import hu.mik.pte.prog5.zh.entity.Student;

public class StudentDTO {
    private Long id;
    private String name;
    private String email;

    public static StudentDTO from(Student student) {
        StudentDTO dto = new StudentDTO();
        dto.id = student.getId();
        dto.name = student.getName();
        dto.email = student.getEmail();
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

    public String getEmail() {
        return this.email;
    }

    public void setEmail(String email) {
        this.email = email;
    }
}
