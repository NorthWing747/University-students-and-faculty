package com.example.university.dto.request;

import jakarta.validation.constraints.*;

public record TeacherRequestDto(
        @NotBlank @Size(max = 100) String firstName,
        @NotBlank @Size(max = 100) String lastName,
        @Size(max = 100) String patronymic,
        @Min(18) @Max(100) Integer age,
        @NotNull Long disciplineId
) {}