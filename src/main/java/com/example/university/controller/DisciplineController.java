package com.example.university.controller;

import com.example.university.dto.request.DisciplineRequestDto;
import com.example.university.dto.response.DisciplineResponseDto;
import com.example.university.service.DisciplineService;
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
@RequestMapping("/api/disciplines")
@RequiredArgsConstructor
@Tag(name = "Disciplines", description = "CRUD для дисциплин")
public class DisciplineController {

    private final DisciplineService disciplineService;

    @PostMapping
    @Operation(summary = "Создать дисциплину",
            description = "Создаём дисциплину и записываем в DTO")
    public ResponseEntity<DisciplineResponseDto> create(@Valid @RequestBody DisciplineRequestDto dto) {
        log.info("Создает дисциплину {}", dto);
        DisciplineResponseDto create = disciplineService.create(dto);
        log.info("Дисциплина создана, id = {}", create.id());
        return ResponseEntity.status(HttpStatus.CREATED).body(create);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Получить дисциплину по id",
            description = "Получаем от DisciplineResponseDto через метод getById Id")
    public ResponseEntity<DisciplineResponseDto> getById(@PathVariable Long id) {
        log.info("GET /discipline/{} - запрос на получение дисциплины по id={}", id, id);
        DisciplineResponseDto response = disciplineService.getById(id);
        log.info("GET /discipline/{} - успешный ответ: {}", id, response);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    @Operation(summary = "Получить все дисциплины")
    public ResponseEntity<List<DisciplineResponseDto>> getAll() {
        log.info("GET /discipline - запрос на получение списка всех дисциплин");
        List<DisciplineResponseDto> discipline = disciplineService.getAll();
        log.info("GET /students - успешный ответ, получено преподавателей: {}", discipline.size());
        return ResponseEntity.ok(discipline);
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