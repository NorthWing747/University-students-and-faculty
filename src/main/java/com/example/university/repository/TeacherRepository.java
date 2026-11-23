package com.example.university.repository;

import com.example.university.entity.Teacher;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TeacherRepository extends JpaRepository<Teacher, Long> {

    @EntityGraph(attributePaths = {"discipline", "students"})
    @Query("select t from Teacher t")
    List<Teacher> findAllWithRelations();

    @EntityGraph(attributePaths = {"discipline", "students"})
    @Query("select t from Teacher t where t.id = :id")
    Optional<Teacher> findByIdWithRelations(@Param("id") Long id);

    @EntityGraph(attributePaths = "discipline")
    @Query("select t from Teacher t where t.discipline.id = :disciplineId")
    List<Teacher> findAllByDisciplineId(@Param("disciplineId") Long disciplineId);

    boolean existsByDisciplineId(Long disciplineId);
}