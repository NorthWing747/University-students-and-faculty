package com.example.university.dto.response;

import java.util.List;

public record TeacherResponseDto(
        Long id,
        String firstName,
        String lastName,
        String patronymic,
        Long age,
        DisciplineResponseDto discipline,
        List<StudentShortDto> students
) {}