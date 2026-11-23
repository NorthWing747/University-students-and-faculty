package com.example.university.service.impl;

import com.example.university.dto.request.DisciplineRequestDto;
import com.example.university.dto.response.DisciplineResponseDto;
import com.example.university.entity.Discipline;
import com.example.university.exception.NotFoundException;
import com.example.university.mapper.DisciplineMapper;
import com.example.university.repository.DisciplineRepository;
import com.example.university.service.DisciplineService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class DisciplineServiceImpl implements DisciplineService {

    private final DisciplineRepository disciplineRepository;
    private final DisciplineMapper disciplineMapper;

    @Override
    @Transactional
    public DisciplineResponseDto create(DisciplineRequestDto dto) {
        Discipline entity = disciplineMapper.toEntity(dto);
        Discipline saved = disciplineRepository.save(entity);
        return disciplineMapper.toDto(saved);
    }

    @Override
    public DisciplineResponseDto getById(Long id) {
        Discipline entity = disciplineRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Discipline with id " + id + " not found"));
        return disciplineMapper.toDto(entity);
    }

    @Override
    public List<DisciplineResponseDto> getAll() {
        return disciplineRepository.findAll().stream()
                .map(disciplineMapper::toDto)
                .toList();
    }

    @Override
    @Transactional
    public DisciplineResponseDto update(Long id, DisciplineRequestDto dto) {
        Discipline entity = disciplineRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Discipline with id " + id + " not found"));
        entity.setName(dto.name());
        return disciplineMapper.toDto(entity);
    }

    @Override
    @Transactional
    public void delete(Long id) {
        if (!disciplineRepository.existsById(id)) {
            throw new NotFoundException("Discipline with id " + id + " not found");
        }
        disciplineRepository.deleteById(id);
    }
}