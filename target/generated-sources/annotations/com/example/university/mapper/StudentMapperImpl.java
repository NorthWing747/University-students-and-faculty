package com.example.university.mapper;

import com.example.university.dto.request.StudentRequestDto;
import com.example.university.dto.response.StudentResponseDto;
import com.example.university.dto.response.TeacherShortDto;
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
public class StudentMapperImpl implements StudentMapper {

    @Override
    public Student toEntity(StudentRequestDto dto) {
        if ( dto == null ) {
            return null;
        }

        Student.StudentBuilder student = Student.builder();

        student.firstName( dto.firstName() );
        student.lastName( dto.lastName() );
        student.patronymic( dto.patronymic() );
        if ( dto.age() != null ) {
            student.age( dto.age().longValue() );
        }

        return student.build();
    }

    @Override
    public StudentResponseDto toDto(Student entity) {
        if ( entity == null ) {
            return null;
        }

        Long id = null;
        String firstName = null;
        String lastName = null;
        String patronymic = null;
        Long age = null;
        List<TeacherShortDto> teachers = null;

        id = entity.getId();
        firstName = entity.getFirstName();
        lastName = entity.getLastName();
        patronymic = entity.getPatronymic();
        age = entity.getAge();
        teachers = teacherListToTeacherShortDtoList( entity.getTeachers() );

        StudentResponseDto studentResponseDto = new StudentResponseDto( id, firstName, lastName, patronymic, age, teachers );

        return studentResponseDto;
    }

    @Override
    public TeacherShortDto toShortDto(Teacher teacher) {
        if ( teacher == null ) {
            return null;
        }

        Long id = null;
        String firstName = null;
        String lastName = null;

        id = teacher.getId();
        firstName = teacher.getFirstName();
        lastName = teacher.getLastName();

        TeacherShortDto teacherShortDto = new TeacherShortDto( id, firstName, lastName );

        return teacherShortDto;
    }

    protected List<TeacherShortDto> teacherListToTeacherShortDtoList(List<Teacher> list) {
        if ( list == null ) {
            return null;
        }

        List<TeacherShortDto> list1 = new ArrayList<TeacherShortDto>( list.size() );
        for ( Teacher teacher : list ) {
            list1.add( toShortDto( teacher ) );
        }

        return list1;
    }
}
