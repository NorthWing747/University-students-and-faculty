package com.example.university.repository;

import com.example.university.entity.Student;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface StudentRepository extends JpaRepository<Student, Long> {
    @EntityGraph(attributePaths = "teachers")
    @Query("select s from Student s")
    List<Student> findAllWithTeachers();

    @EntityGraph(attributePaths = "teachers")
    @Query("select s from Student s where s.id = :id")
    Optional<Student> findByIdWithTeachers(Long id);
}