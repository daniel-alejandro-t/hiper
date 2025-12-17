package com.hiper.hiper.repository;

import com.hiper.hiper.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Repositorio para la entidad Course.
 */
@Repository
public interface CourseRepository extends JpaRepository<Course, Long> {

    Optional<Course> findByName(String name);

    List<Course> findByAcademicYear(String academicYear);

    @Query("SELECT c FROM Course c LEFT JOIN FETCH c.students LEFT JOIN FETCH c.subjects WHERE c.id = :id")
    Optional<Course> findByIdWithStudentsAndSubjects(Long id);

    boolean existsByName(String name);
}
