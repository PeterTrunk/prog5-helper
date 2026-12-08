package hu.mik.pte.prog5.zh.dto;

import jakarta.validation.constraints.NotBlank;

public class SaveCourseDTO {
    private Long id;

    @NotBlank
    private String name;
}
