package com.example.university.service.impl;

import com.example.university.dto.request.StudentRequestDto;
import com.example.university.dto.response.StudentResponseDto;
import com.example.university.entity.Student;
import com.example.university.entity.Teacher;
import com.example.university.exception.NotFoundException;
import com.example.university.mapper.StudentMapper;
import com.example.university.repository.StudentRepository;
import com.example.university.repository.TeacherRepository;
import com.example.university.service.StudentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class StudentServiceImpl implements StudentService {

    private final StudentRepository studentRepository;
    private final TeacherRepository teacherRepository;
    private final StudentMapper studentMapper;

    @Override
    @Transactional
    public StudentResponseDto create(StudentRequestDto dto) {
        Student entity = studentMapper.toEntity(dto);
        entity.setTeachers(resolveTeachers(dto.teacherIds()));
        Student saved = studentRepository.save(entity);
        return studentMapper.toDto(saved);
    }

    @Override
    public StudentResponseDto getById(Long id) {
        Student entity = studentRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Student with id " + id + " not found"));
        return studentMapper.toDto(entity);
    }

    @Override
    public List<StudentResponseDto> getAll() {
        return studentRepository.findAll().stream()
                .map(studentMapper::toDto)
                .toList();
    }

    @Override
    @Transactional
    public StudentResponseDto update(Long id, StudentRequestDto dto) {
        Student entity = studentRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Student with id " + id + " not found"));

        entity.setFirstName(dto.firstName());
        entity.setLastName(dto.lastName());
        entity.setPatronymic(dto.patronymic());
        entity.setAge(dto.age() == null ? null : dto.age().longValue());

        // синхронизируем many-to-many со стороны владельца
        List<Teacher> newTeachers = resolveTeachers(dto.teacherIds());
        entity.getTeachers().clear();
        entity.getTeachers().addAll(newTeachers);

        return studentMapper.toDto(entity);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        if (!studentRepository.existsById(id)) {
            throw new NotFoundException("Student with id " + id + " not found");
        }
        studentRepository.deleteById(id);
    }

    private List<Teacher> resolveTeachers(List<Long> teacherIds) {
        if (teacherIds == null || teacherIds.isEmpty()) {
            return List.of();
        }
        List<Teacher> teachers = teacherRepository.findAllById(teacherIds);
        if (teachers.size() != teacherIds.size()) {
            throw new NotFoundException("Some teachers not found for ids: " + teacherIds);
        }
        return teachers;
    }
}