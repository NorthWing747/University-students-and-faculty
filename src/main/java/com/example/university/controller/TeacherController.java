package com.example.university.controller;

import com.example.university.dto.request.TeacherRequestDto;
import com.example.university.dto.response.TeacherResponseDto;
import com.example.university.service.TeacherService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/teachers")
@RequiredArgsConstructor
@Tag(name = "Teachers", description = "CRUD для преподавателей")
public class TeacherController {

    private final TeacherService teacherService;

    @PostMapping
    @Operation(summary = "Создать преподавателя")
    public ResponseEntity<TeacherResponseDto> create(@Valid @RequestBody TeacherRequestDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(teacherService.create(dto));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Получить преподавателя по id")
    public ResponseEntity<TeacherResponseDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(teacherService.getById(id));
    }

    @GetMapping
    @Operation(summary = "Получить всех преподавателей")
    public ResponseEntity<List<TeacherResponseDto>> getAll() {
        return ResponseEntity.ok(teacherService.getAll());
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