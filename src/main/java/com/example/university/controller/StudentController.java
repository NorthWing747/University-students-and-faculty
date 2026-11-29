package com.example.university.controller;

import com.example.university.dto.request.StudentRequestDto;
import com.example.university.dto.response.StudentResponseDto;
import com.example.university.service.StudentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Slf4j
@RestController
@RequestMapping("/api/students")
@RequiredArgsConstructor
@Tag(name = "Students", description = "CRUD для студентов")
public class StudentController {

    private final StudentService studentService;

    @PostMapping
    @Operation(summary = "Создать студента",
            description = "Создаёт ученика и записывает в DTO")
    public ResponseEntity<StudentResponseDto> create(@Valid @RequestBody StudentRequestDto dto) {
        log.info("Создаёт ученика {}", dto);
        StudentResponseDto created = studentService.create(dto);
        log.info("Студент создан, id={}", created.id());
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Получить студента по id",
            description = " Получаем от StudentResponseDto через метод getById Id")
    public ResponseEntity<StudentResponseDto> getById(@PathVariable Long id) {
        log.info("GET /student/{} - запрос на получение преподавателя по id={}",id, id);
        StudentResponseDto responce = studentService.getById(id);
        log.info("GET /student/{} - успешный ответ: {}", id, responce);
        return ResponseEntity.ok(responce);
    }

    @GetMapping
    @Operation(summary = "Получить всех студентов")
    public ResponseEntity<List<StudentResponseDto>> getAll() {
        log.info("GET /students - запрос на получение списка всех преподавателей");
        List<StudentResponseDto> students =studentService.getAll();
        log.info("GET /students - успешный ответ, получено преподавателей: {}", students.size());
        return ResponseEntity.ok(students);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Обновить студента")
    public ResponseEntity<StudentResponseDto> update(
            @PathVariable Long id,
            @Valid @RequestBody StudentRequestDto dto) {
        return ResponseEntity.ok(studentService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Удалить студента")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        studentService.delete(id);
        return ResponseEntity.noContent().build();
    }
}