package com.beeknowledge.repository;

import com.beeknowledge.entity.Specialization;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Specialization Repository
 */
@Repository
public interface SpecializationRepository extends JpaRepository<Specialization, Integer> {

    /**
     * Tìm specialization theo slug
     */
    Optional<Specialization> findBySlug(String slug);

    /**
     * Lấy tất cả specializations thuộc 1 major
     */
    List<Specialization> findByMajorId(Integer majorId);

    /**
     * Tìm specialization kèm theo major (JOIN FETCH để tránh N+1)
     */
    @Query("SELECT s FROM Specialization s JOIN FETCH s.major WHERE s.id = :id")
    Optional<Specialization> findByIdWithMajor(@Param("id") Integer id);

    /**
     * Lấy tất cả specializations kèm major
     */
    @Query("SELECT s FROM Specialization s JOIN FETCH s.major")
    List<Specialization> findAllWithMajor();
}