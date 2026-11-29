package com.example.university.service.impl;

import com.example.university.dto.request.TeacherRequestDto;
import com.example.university.dto.response.TeacherResponseDto;
import com.example.university.entity.Discipline;
import com.example.university.entity.Teacher;
import com.example.university.exception.NotFoundException;
import com.example.university.mapper.TeacherMapper;
import com.example.university.repository.DisciplineRepository;
import com.example.university.repository.TeacherRepository;
import com.example.university.service.TeacherService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class TeacherServiceImpl implements TeacherService {

    private final TeacherRepository teacherRepository;
    private final DisciplineRepository disciplineRepository;
    private final TeacherMapper teacherMapper;

    @Override
    @Transactional
    public TeacherResponseDto create(TeacherRequestDto dto) {
        Discipline discipline = disciplineRepository.findById(dto.disciplineId())
                .orElseThrow(() -> new NotFoundException("Discipline with id " + dto.disciplineId() + " not found"));

        Teacher entity = teacherMapper.toEntity(dto);
        entity.setDiscipline(discipline);
        Teacher saved = teacherRepository.save(entity);
        return teacherMapper.toDto(saved);
    }

    @Override
    public TeacherResponseDto getById(Long id) {
        Teacher entity = teacherRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Teacher with id " + id + " not found"));
        return teacherMapper.toDto(entity);
    }

    @Override
    public List<TeacherResponseDto> getAll() {
        return teacherRepository.findAll().stream()
                .map(teacherMapper::toDto)
                .toList();
    }

    @Override
    @Transactional
    public TeacherResponseDto update(Long id, TeacherRequestDto dto) {
        Teacher entity = teacherRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Teacher with id " + id + " not found"));

        Discipline discipline = disciplineRepository.findById(dto.disciplineId())
                .orElseThrow(() -> new NotFoundException("Discipline with id " + dto.disciplineId() + " not found"));

        entity.setFirstName(dto.firstName());
        entity.setLastName(dto.lastName());
        entity.setPatronymic(dto.patronymic());
        entity.setAge(dto.age() == null ? null : dto.age().longValue());
        entity.setDiscipline(discipline);

        return teacherMapper.toDto(entity);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        Teacher entity = teacherRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Teacher with id " + id + " not found"));

        // отвязываем от студентов, чтобы не было constraint violation
        for (var student : new java.util.ArrayList<>(entity.getStudents())) {
            student.getTeachers().remove(entity);
        }
        entity.getStudents().clear();

        teacherRepository.delete(entity);
    }
}