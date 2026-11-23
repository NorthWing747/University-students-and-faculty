package com.example.university.service;

import com.example.university.dto.request.DisciplineRequestDto;
import com.example.university.dto.response.DisciplineResponseDto;

import java.util.List;

public interface DisciplineService {
    DisciplineResponseDto create(DisciplineRequestDto dto);
    DisciplineResponseDto getById(Long id);
    List<DisciplineResponseDto> getAll();
    DisciplineResponseDto update(Long id, DisciplineRequestDto dto);
    void delete(Long id);
}