package com.example.university.service;

import com.example.university.dto.request.TeacherRequestDto;
import com.example.university.dto.response.TeacherResponseDto;

import java.util.List;

public interface TeacherService {
    TeacherResponseDto create(TeacherRequestDto dto);
    TeacherResponseDto getById(Long id);
    List<TeacherResponseDto> getAll();
    TeacherResponseDto update(Long id, TeacherRequestDto dto);
    void delete(Long id);
}