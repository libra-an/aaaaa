package com.beeknowledge.repository;

import com.beeknowledge.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Course Repository
 */
@Repository
public interface CourseRepository extends JpaRepository<Course, Integer> {

    /**
     * Tìm course theo tên (K17, K18...)
     */
    Optional<Course> findByName(String name);

    /**
     * Check tên course đã tồn tại chưa
     */
    boolean existsByName(String name);

    /**
     * Tìm course theo năm bắt đầu
     */
    Optional<Course> findByStartYear(Integer startYear);
}