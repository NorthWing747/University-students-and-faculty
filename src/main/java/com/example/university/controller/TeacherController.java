package com.example.university.controller;

import com.example.university.dto.request.TeacherRequestDto;
import com.example.university.dto.response.TeacherResponseDto;
import com.example.university.service.TeacherService;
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
@RequestMapping("/api/teachers")
@RequiredArgsConstructor
@Tag(name = "Teachers", description = "CRUD для преподавателей")
public class TeacherController {

    private final TeacherService teacherService;

    @PostMapping
    @Operation(summary = "Создать преподавателя",
               description = "Создаёт преподаватели и записывает в DTO")
    public ResponseEntity<TeacherResponseDto> create(@Valid @RequestBody TeacherRequestDto dto) {
        log.info("Создание преподавателя: {}", dto);
        TeacherResponseDto created = teacherService.create(dto);
        log.info("Преподаватель создан, id={}", created.id());
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Получить преподавателя по id",
            description = " Получаем от TeacherResponseDto через метод getById Id")
    public ResponseEntity<TeacherResponseDto> getById(@PathVariable Long id) {
        log.info("GET /teachers/{} - запрос на получение преподавателя по id={}", id, id);
        TeacherResponseDto response = teacherService.getById(id);
        log.info("GET /teachers/{} - успешный ответ: {}", id, response);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    @Operation(summary = "Получить всех преподавателей")
    public ResponseEntity<List<TeacherResponseDto>> getAll() {
        log.info("GET /teachers - запрос на получение списка всех преподавателей");
        List<TeacherResponseDto> teachers = teacherService.getAll();
        log.info("GET /teachers - успешный ответ, получено преподавателей: {}", teachers.size());
        return ResponseEntity.ok(teachers);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Обновить преподавателя")
    public ResponseEntity<TeacherResponseDto> update(
            @PathVariable Long id,
            @Valid @RequestBody TeacherRequestDto dto) {
        return ResponseEntity.ok(teacherService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Удалить преподавателя")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        teacherService.delete(id);
        return ResponseEntity.noContent().build();
    }
}