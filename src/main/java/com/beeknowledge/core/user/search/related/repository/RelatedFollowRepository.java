package com.beeknowledge.core.user.search.related.repository;

import com.beeknowledge.entity.Follower;
import com.beeknowledge.entity.User;
import com.beeknowledge.entity.Follower.FollowerId;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface RelatedFollowRepository extends JpaRepository<Follower, FollowerId> {

    /**
     * Danh sách người mà user này đang theo dõi (following)
     */
    @Query("SELECT f.following FROM Follower f WHERE f.id.followerId = :userId")
    List<User> findAllFollowing(@Param("userId") UUID userId);

    /**
     * Danh sách người đang theo dõi user này (followers)
     */
    @Query("SELECT f.follower FROM Follower f WHERE f.id.followingId = :userId")
    List<User> findAllFollowers(@Param("userId") UUID userId);
}
