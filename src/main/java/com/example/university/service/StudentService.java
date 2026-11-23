package com.example.university.service;

import com.example.university.dto.request.StudentRequestDto;
import com.example.university.dto.response.StudentResponseDto;

import java.util.List;

public interface StudentService {
    StudentResponseDto create(StudentRequestDto dto);
    StudentResponseDto getById(Long id);
    List<StudentResponseDto> getAll();
    StudentResponseDto update(Long id, StudentRequestDto dto);
    void delete(Long id);
}