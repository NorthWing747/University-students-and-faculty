package com.example.university.dto.request;

import jakarta.validation.constraints.*;
import java.util.List;

public record StudentRequestDto(
        @NotBlank @Size(max = 100) String firstName,
        @NotBlank @Size(max = 100) String lastName,
        @Size(max = 100) String patronymic,
        @Min(16) @Max(100) Integer age,
        List<Long> teacherIds
) {}