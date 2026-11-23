package com.example.university.dto.response;

import java.util.List;

public record StudentResponseDto(
        Long id,
        String firstName,
        String lastName,
        String patronymic,
        Long age,
        List<TeacherShortDto> teachers
) {}