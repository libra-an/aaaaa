package com.beeknowledge.repository;

import com.beeknowledge.entity.Tag;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

/**
 * Tag Repository
 */
@Repository
public interface TagRepository extends JpaRepository<Tag, Integer> {

    /**
     * Tìm tag theo tên
     */
    Optional<Tag> findByName(String name);

    /**
     * Tìm tag theo slug
     */
    Optional<Tag> findBySlug(String slug);

    /**
     * Check tên tag đã tồn tại chưa
     */
    boolean existsByName(String name);

    /**
     * Lấy top tags (theo post count)
     */
    @Query("SELECT t FROM Tag t ORDER BY t.postCount DESC")
    List<Tag> findTopTags();

    /**
     * Search tags theo tên (LIKE)
     */
    List<Tag> findByNameContainingIgnoreCase(String keyword);
}