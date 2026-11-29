package com.example.university.mapper;

import com.example.university.dto.request.TeacherRequestDto;
import com.example.university.dto.response.DisciplineResponseDto;
import com.example.university.dto.response.StudentShortDto;
import com.example.university.dto.response.TeacherResponseDto;
import com.example.university.entity.Discipline;
import com.example.university.entity.Student;
import com.example.university.entity.Teacher;
import java.util.ArrayList;
import java.util.List;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-11-28T16:09:53+0300",
    comments = "version: 1.6.3, compiler: javac, environment: Java 23 (Oracle Corporation)"
)
@Component
public class TeacherMapperImpl implements TeacherMapper {

    @Override
    public Teacher toEntity(TeacherRequestDto dto) {
        if ( dto == null ) {
            return null;
        }

        Teacher teacher = new Teacher();

        teacher.setFirstName( dto.firstName() );
        teacher.setLastName( dto.lastName() );
        teacher.setPatronymic( dto.patronymic() );
        if ( dto.age() != null ) {
            teacher.setAge( dto.age().longValue() );
        }

        return teacher;
    }

    @Override
    public TeacherResponseDto toDto(Teacher entity) {
        if ( entity == null ) {
            return null;
        }

        Long id = null;
        String firstName = null;
        String lastName = null;
        String patronymic = null;
        Long age = null;
        DisciplineResponseDto discipline = null;
        List<StudentShortDto> students = null;

        id = entity.getId();
        firstName = entity.getFirstName();
        lastName = entity.getLastName();
        patronymic = entity.getPatronymic();
        age = entity.getAge();
        discipline = toDisciplineDto( entity.getDiscipline() );
        students = studentListToStudentShortDtoList( entity.getStudents() );

        TeacherResponseDto teacherResponseDto = new TeacherResponseDto( id, firstName, lastName, patronymic, age, discipline, students );

        return teacherResponseDto;
    }

    @Override
    public DisciplineResponseDto toDisciplineDto(Discipline discipline) {
        if ( discipline == null ) {
            return null;
        }

        Long id = null;
        String name = null;

        id = discipline.getId();
        name = discipline.getName();

        DisciplineResponseDto disciplineResponseDto = new DisciplineResponseDto( id, name );

        return disciplineResponseDto;
    }

    @Override
    public StudentShortDto toStudentShortDto(Student student) {
        if ( student == null ) {
            return null;
        }

        Long id = null;
        String firstName = null;
        String lastName = null;

        id = student.getId();
        firstName = student.getFirstName();
        lastName = student.getLastName();

        StudentShortDto studentShortDto = new StudentShortDto( id, firstName, lastName );

        return studentShortDto;
    }

    protected List<StudentShortDto> studentListToStudentShortDtoList(List<Student> list) {
        if ( list == null ) {
            return null;
        }

        List<StudentShortDto> list1 = new ArrayList<StudentShortDto>( list.size() );
        for ( Student student : list ) {
            list1.add( toStudentShortDto( student ) );
        }

        return list1;
    }
}
