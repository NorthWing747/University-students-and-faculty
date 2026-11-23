package com.example.university.mapper;

import com.example.university.dto.request.StudentRequestDto;
import com.example.university.dto.response.StudentResponseDto;
import com.example.university.dto.response.TeacherShortDto;
import com.example.university.entity.Student;
import com.example.university.entity.Teacher;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface StudentMapper {

    @Mapping(target = "teachers", ignore = true)
    @Mapping(target = "id", ignore = true)
    Student toEntity(StudentRequestDto dto);

    StudentResponseDto toDto(Student entity);

    TeacherShortDto toShortDto(Teacher teacher);
}