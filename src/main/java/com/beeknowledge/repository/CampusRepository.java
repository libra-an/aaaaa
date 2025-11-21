package com.beeknowledge.repository;

import com.beeknowledge.entity.Campus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

/**
 * Campus Repository
 */
@Repository
public interface CampusRepository extends JpaRepository<Campus, Integer> {

    /**
     * Tìm campus theo tên
     */
    Optional<Campus> findByName(String name);

    /**
     * Check tên campus đã tồn tại chưa
     */
    boolean existsByName(String name);
}