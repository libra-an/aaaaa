package com.beeknowledge.repository;

import com.beeknowledge.entity.Follower;
import com.beeknowledge.entity.User;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface FollowerRepository extends JpaRepository<Follower, Long> {
    @Query("SELECT f.follower FROM Follower f WHERE f.following.id = :userId ORDER BY f.followedAt DESC")
    List<User> findFollowersByUserId(@Param("userId") UUID userId);
    @Query("SELECT f.following FROM Follower f WHERE f.follower.id = :userId ORDER BY f.followedAt DESC")
    List<User> findFollowingByUserId(@Param("userId") UUID userId);
    @Query("SELECT COUNT(f) FROM Follower f WHERE f.id.followingId = :userId")
    Long countFollowersByUserId(@Param("userId") UUID userId);
    @Query("SELECT COUNT(f) FROM Follower f WHERE f.id.followerId = :userId")
    Long countFollowingByUserId(@Param("userId") UUID userId);
    @Query("SELECT CASE WHEN COUNT(f) > 0 THEN TRUE ELSE FALSE END " +
            "FROM Follower f " +
            "WHERE f.follower.id = :followerId AND f.following.id = :followingId")
    boolean existsByFollowerIdAndFollowingId(@Param("followerId") UUID followerId,
                                             @Param("followingId") UUID followingId);
    @Transactional
    long deleteByFollowerIdAndFollowingId(UUID followerId, UUID followingId);

}