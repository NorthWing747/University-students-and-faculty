package com.example.university.mapper;

import com.example.university.dto.request.DisciplineRequestDto;
import com.example.university.dto.response.DisciplineResponseDto;
import com.example.university.entity.Discipline;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-11-23T11:16:24+0300",
    comments = "version: 1.6.3, compiler: javac, environment: Java 23 (Oracle Corporation)"
)
@Component
public class DisciplineMapperImpl implements DisciplineMapper {

    @Override
    public Discipline toEntity(DisciplineRequestDto dto) {
        if ( dto == null ) {
            return null;
        }

        Discipline discipline = new Discipline();

        discipline.setName( dto.name() );

        return discipline;
    }

    @Override
    public DisciplineResponseDto toDto(Discipline entity) {
        if ( entity == null ) {
            return null;
        }

        Long id = null;
        String name = null;

        id = entity.getId();
        name = entity.getName();

        DisciplineResponseDto disciplineResponseDto = new DisciplineResponseDto( id, name );

        return disciplineResponseDto;
    }
}
