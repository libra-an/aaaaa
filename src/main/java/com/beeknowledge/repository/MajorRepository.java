package com.beeknowledge.repository;

import com.beeknowledge.entity.Major;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Major Repository
 */
@Repository
public interface MajorRepository extends JpaRepository<Major, Integer> {

    /**
     * Tìm major theo tên
     */
    Optional<Major> findByName(String name);

    /**
     * Tìm major theo slug
     */
    Optional<Major> findBySlug(String slug);

    /**
     * Check tên major đã tồn tại chưa
     */
    boolean existsByName(String name);
}