package com.example.university.mapper;

import com.example.university.dto.request.TeacherRequestDto;
import com.example.university.dto.response.DisciplineResponseDto;
import com.example.university.dto.response.StudentShortDto;
import com.example.university.dto.response.TeacherResponseDto;
import com.example.university.entity.Discipline;
import com.example.university.entity.Student;
import com.example.university.entity.Teacher;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface TeacherMapper {

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "discipline", ignore = true)
    @Mapping(target = "students", ignore = true)
    Teacher toEntity(TeacherRequestDto dto);

    TeacherResponseDto toDto(Teacher entity);

    //List<TeacherResponseDto> toDtoList(List<Teacher> entities);

    DisciplineResponseDto toDisciplineDto(Discipline discipline);

    StudentShortDto toStudentShortDto(Student student);
}