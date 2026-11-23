package com.example.university.controller;

import com.example.university.dto.request.DisciplineRequestDto;
import com.example.university.dto.response.DisciplineResponseDto;
import com.example.university.service.DisciplineService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/disciplines")
@RequiredArgsConstructor
@Tag(name = "Disciplines", description = "CRUD для дисциплин")
public class DisciplineController {

    private final DisciplineService disciplineService;

    @PostMapping
    @Operation(summary = "Создать дисциплину")
    public ResponseEntity<DisciplineResponseDto> create(@Valid @RequestBody DisciplineRequestDto dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(disciplineService.create(dto));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Получить дисциплину по id")
    public ResponseEntity<DisciplineResponseDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(disciplineService.getById(id));
    }

    @GetMapping
    @Operation(summary = "Получить все дисциплины")
    public ResponseEntity<List<DisciplineResponseDto>> getAll() {
        return ResponseEntity.ok(disciplineService.getAll());
    }

    @PutMapping("/{id}")
    @Operation(summary = "Обновить дисциплину")
    public ResponseEntity<DisciplineResponseDto> update(
            @PathVariable Long id,
            @Valid @RequestBody DisciplineRequestDto dto) {
        return ResponseEntity.ok(disciplineService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Удалить дисциплину")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        disciplineService.delete(id);
        return ResponseEntity.noContent().build();
    }
}