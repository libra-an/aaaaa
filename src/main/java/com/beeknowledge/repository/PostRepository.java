    // ========== PostRepository - Thêm method ==========
    package com.beeknowledge.repository;

    import com.beeknowledge.entity.Post;
    import com.beeknowledge.entity.PostTag;
    import com.beeknowledge.model.enums.PostStatus;
    import jakarta.persistence.criteria.Subquery;
    import org.springframework.data.domain.Page;
    import org.springframework.data.domain.Pageable;
    import org.springframework.data.domain.Sort;
    import org.springframework.data.jpa.domain.Specification;
    import org.springframework.data.jpa.repository.JpaRepository;
    import org.springframework.data.jpa.repository.Query;
    import org.springframework.data.repository.query.Param;
    import org.springframework.stereotype.Repository;

    import java.util.List;
    import java.util.UUID;

    @Repository
    public interface PostRepository extends JpaRepository<Post, UUID> {
        Page<Post> findByStatusAndDeletedAtIsNullOrderByCreatedAtDesc(
                PostStatus status,
                Pageable pageable
        );
        int countByStatusAndDeletedAtIsNull(PostStatus status);
        Page<Post> findByUserId(UUID userId, Pageable pageable);
        List<Post> findByUserId(UUID userId, Sort sort);
        List<Post> findByUserIdAndStatus(UUID userId, PostStatus status, Sort sort);
        long countByUserId(UUID userId);


        @Query("SELECT p.id, COUNT(DISTINCT c.id), COUNT(DISTINCT l.id) " +
                "FROM Post p " +
                "LEFT JOIN p.comments c " +
                "LEFT JOIN p.likes l " +
                "WHERE p IN :posts " +
                "GROUP BY p.id")
        List<Object[]> countInteractionsForPosts(@Param("posts") List<Post> posts);

        Page<Post> findAll(Specification<Post> spec, Pageable pageable);

        // ============================================
        // SPECIFICATIONS (Dùng cho truy vấn động)
        // ============================================
        class Specs {

            public static Specification<Post> hasMajor(Integer majorId) {
                return (root, query, cb) -> majorId == null ? null :
                        cb.isMember(majorId, root.get("majors"));
            }

            public static Specification<Post> hasSubject(Integer subjectId) {
                return (root, query, cb) -> {
                    if (subjectId == null) {
                        return null;
                    }

                    Subquery<PostTag> postTagSubquery = query.subquery(PostTag.class);
                    jakarta.persistence.criteria.Root<PostTag> subRoot = postTagSubquery.from(PostTag.class);

                    postTagSubquery.select(subRoot);

                    postTagSubquery.where(
                            cb.equal(subRoot.get("post"), root),
                            cb.equal(subRoot.get("tag").get("id"), subjectId)
                    );

                    return cb.exists(postTagSubquery);
                };
            }

            public static Specification<Post> hasKeyword(String keyword) {
                return null;
            }

            public static Specification<Post> isPublished() {
                return (root, query, cb) -> cb.equal(root.get("status"), PostStatus.PUBLISHED);
            }
        }
    }
