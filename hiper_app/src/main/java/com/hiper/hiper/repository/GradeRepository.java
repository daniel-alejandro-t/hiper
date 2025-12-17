package com.hiper.hiper.repository;

import com.hiper.hiper.entity.Grade;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

/**
 * Repositorio para la entidad Grade.
 */
@Repository
public interface GradeRepository extends JpaRepository<Grade, Long> {

    List<Grade> findByStudentId(Long studentId);

    List<Grade> findBySubjectId(Long subjectId);

    List<Grade> findByStudentIdAndSubjectId(Long studentId, Long subjectId);

    @Query("SELECT AVG(g.score) FROM Grade g WHERE g.student.id = :studentId")
    Double calculateAverageByStudentId(@Param("studentId") Long studentId);

    @Query("SELECT AVG(g.score) FROM Grade g WHERE g.subject.id = :subjectId")
    Double calculateAverageBySubjectId(@Param("subjectId") Long subjectId);

    @Query("SELECT AVG(g.score) FROM Grade g")
    Double calculateGeneralAverage();

    @Query("SELECT AVG(g.score) FROM Grade g WHERE g.student.course.id = :courseId")
    Double calculateAverageByCourseId(@Param("courseId") Long courseId);

    @Query("SELECT g FROM Grade g JOIN FETCH g.student JOIN FETCH g.subject WHERE g.student.id = :studentId")
    List<Grade> findByStudentIdWithDetails(@Param("studentId") Long studentId);

    @Query("SELECT g FROM Grade g JOIN FETCH g.student JOIN FETCH g.subject")
    List<Grade> findAllWithDetails();

    boolean existsByStudentIdAndSubjectId(Long studentId, Long subjectId);
}
