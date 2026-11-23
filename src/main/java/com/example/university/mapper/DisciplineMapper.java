package com.example.university.mapper;

import com.example.university.dto.request.DisciplineRequestDto;
import com.example.university.dto.response.DisciplineResponseDto;
import com.example.university.entity.Discipline;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")

public interface DisciplineMapper {

    @Mapping(target = "id", ignore = true)
    Discipline toEntity(DisciplineRequestDto dto);
    DisciplineResponseDto toDto(Discipline entity);
}