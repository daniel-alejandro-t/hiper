package com.hiper.hiper.repository;

import com.hiper.hiper.entity.Subject;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repositorio para la entidad Subject.
 */
@Repository
public interface SubjectRepository extends JpaRepository<Subject, Long> {

    Optional<Subject> findByName(String name);

    List<Subject> findByCourseId(Long courseId);

    @Query("SELECT s FROM Subject s LEFT JOIN FETCH s.grades WHERE s.id = :id")
    Optional<Subject> findByIdWithGrades(@Param("id") Long id);

    boolean existsByName(String name);

    @Query("SELECT s FROM Subject s WHERE s.course.id = :courseId")
    List<Subject> findAllByCourseId(@Param("courseId") Long courseId);
}
