package com.example.university.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record DisciplineRequestDto(
        @NotBlank @Size(max = 200) String name
) {}