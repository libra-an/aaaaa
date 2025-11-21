package com.beeknowledge.repository;

import com.beeknowledge.entity.Badge;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Badge Repository
 */
@Repository
public interface BadgeRepository extends JpaRepository<Badge, Integer> {

    /**
     * Tìm badge theo slug
     */
    Optional<Badge> findBySlug(String slug);

    /**
     * Tìm badge theo criteria type
     */
    List<Badge> findByCriteriaType(String criteriaType);

    /**
     * Tìm badges user có thể đạt được (theo điểm hiện tại)
     */
    @Query("SELECT b FROM Badge b WHERE b.criteriaType = 'POINTS' " +
            "AND b.criteriaValue <= :currentPoints")
    List<Badge> findEligibleBadgesByPoints(@Param("currentPoints") Integer currentPoints);
}