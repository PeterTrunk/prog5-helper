package hu.mik.pte.prog5.zh.dto;

import jakarta.validation.constraints.NotBlank;

public class SaveCourseDTO {
    private Long id;

    @NotBlank(message = "Nem lehet üres!")
    private String name;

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
