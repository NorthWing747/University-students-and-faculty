package com.example.university.service;

import com.example.university.dto.request.StudentRequestDto;
import com.example.university.dto.response.StudentResponseDto;
import com.example.university.entity.Student;
import com.example.university.entity.Teacher;
import com.example.university.repository.StudentRepository;
import com.example.university.repository.TeacherRepository;
import com.example.university.service.impl.StudentServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.List;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.when;
import com.example.university.exception.NotFoundException;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import com.example.university.mapper.StudentMapper;

@ExtendWith(MockitoExtension.class)
class StudentServiceImplTest{

   @Mock
    private StudentRepository studentRepository; //репозиторий заглушка

    @Mock
    private TeacherRepository teacherRepository; // такая же фигня

    @Mock
    private StudentMapper studentMapper;

    @InjectMocks
    private StudentServiceImpl studentService; // место внедрения моков


    @Test
    void create_shouldReturnSavedStudent() {
        // Входные данные от клиента
        StudentRequestDto requestDto = new StudentRequestDto(
                "Иван", "Иванов", "Иванович", 20, List.of(1L, 2L)
        );

        // Преподаватели, которых "найдёт" фейковый репозиторий
        Teacher teacher1 = new Teacher();
        teacher1.setId(1L);
        Teacher teacher2 = new Teacher();
        teacher2.setId(2L);

        // Что вернёт маппер при создании сущности
        Student studentEntity = new Student();

        // Что вернёт репозиторий при сохранении
        Student savedStudent = new Student();
        savedStudent.setId(100L);
        savedStudent.setFirstName("Иван");

        // Что вернёт маппер при преобразовании обратно в DTO
        StudentResponseDto expectedResponse = new StudentResponseDto(
                100L, "Иван", "Иванов", "Иванович", 20L, List.of()
        );


        // 2. Настройка поведения моков (Mockito)
        // Когда маппер получит requestDto, верни studentEntity
        when(studentMapper.toEntity(requestDto)).thenReturn(studentEntity);
        // Когда репозиторий учителей попросят найти учителей по ID [1, 2], верни их
        when(teacherRepository.findAllById(List.of(1L, 2L))).thenReturn(List.of(teacher1, teacher2));
        // Когда репозиторий студентов сохранит studentEntity, верни savedStudent
        when(studentRepository.save(studentEntity)).thenReturn(savedStudent);
        // Когда маппер попросят сделать DTO из savedStudent, верни expectedResponse
        when(studentMapper.toDto(savedStudent)).thenReturn(expectedResponse);

        // 3. Act (Вызов метода)
        StudentResponseDto actualResponse = studentService.create(requestDto);

        // 4. Assert (Проверка результатов)
        assertNotNull(actualResponse);
        assertEquals(100L, actualResponse.id());

        // Проверяем, что сервис правильно привязал учителей к студенту перед сохранением
        assertEquals(2, studentEntity.getTeachers().size());

        // Проверяем, что методы моков были вызваны
        verify(studentRepository, times(1)).save(studentEntity);
    }

    @Test
    void create_shouldThrowException_whenTeacherNotFound() {
        // Arrange
        StudentRequestDto requestDto = new StudentRequestDto(
                "Иван", "Иванов", "Иванович", 20, List.of(1L, 2L)
        );

        Student studentEntity = new Student();
        Teacher teacher1 = new Teacher();
        teacher1.setId(1L);

        // Настраиваем моки: маппер вернет сущность, а репозиторий найдет только 1 учителя вместо 2
        when(studentMapper.toEntity(requestDto)).thenReturn(studentEntity);
        when(teacherRepository.findAllById(List.of(1L, 2L))).thenReturn(List.of(teacher1));

        // Act & Assert (Проверяем, что выброшено нужное исключение)
        NotFoundException exception = assertThrows(
                NotFoundException.class,
                () -> studentService.create(requestDto)
        );

        // Проверяем текст ошибки
        assertTrue(exception.getMessage().contains("Some teachers not found"));

        // Проверяем, что до сохранения в БД дело не дошло
        verify(studentRepository, never()).save(any(Student.class));
    }


}
