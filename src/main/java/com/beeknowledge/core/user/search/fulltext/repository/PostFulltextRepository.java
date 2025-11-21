package com.beeknowledge.core.user.search.fulltext.repository;

import com.beeknowledge.core.user.search.fulltext.dto.FulltextPostResponse;
import com.beeknowledge.core.user.search.fulltext.model.PostSearchFilter;
import com.beeknowledge.model.enums.PostStatus;
import com.beeknowledge.model.enums.PostType;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.*;

@Repository
@RequiredArgsConstructor
public class PostFulltextRepository {

    private final EntityManager entityManager;

    public List<FulltextPostResponse> searchPosts(PostSearchFilter filter) {
        StringBuilder sql = new StringBuilder();
        Map<String, Object> params = new HashMap<>();

        sql.append("""
        SELECT 
            p.id,
            p.title,
            p.content,
            p.slug,
            p.category,
            p.thumbnail_url,
            p.view_count,
            p.is_pinned,
            p.post_type,
            p.status,
            p.published_at,
            p.created_at,
            p.updated_at,
            u.id AS author_id,
            u.full_name AS author_name,
            u.profile_image_url AS author_profile_image_url,
            (SELECT COUNT(*) FROM posts p2 WHERE p2.user_id = u.id AND p2.status = 'PUBLISHED') AS author_post_count,
            (SELECT COUNT(*) FROM likes l WHERE l.post_id = p.id) AS like_count,
                        (SELECT COUNT(*) FROM comments c WHERE c.post_id = p.id) AS comment_count,
                        (SELECT GROUP_CONCAT(t.name SEPARATOR ', ')
                            FROM post_tags pt
                            JOIN tags t ON t.id = pt.tag_id
                            WHERE pt.post_id = p.id) AS tags,
        """);

        boolean hasKeyword = filter.getKeyword() != null && !filter.getKeyword().isEmpty();
        boolean useFulltext = hasKeyword && filter.getKeyword().length() >= 3;

        if (useFulltext) {
            sql.append(" MATCH(p.title, p.content, p.category) AGAINST(:keyword IN BOOLEAN MODE) AS score ");
        } else if (hasKeyword) {
            sql.append(" 0 AS score ");
        } else {
            sql.append(" NULL AS score ");
        }

        sql.append(" FROM posts p ");
        sql.append(" JOIN users u ON u.id = p.user_id ");
        sql.append(" WHERE p.deleted_at IS NULL AND p.status = 'PUBLISHED' ");

        // fulltext hoặc LIKE search
        if (hasKeyword) {
            if (useFulltext) {
                sql.append(" AND MATCH(p.title, p.content, p.category) AGAINST(:keyword IN BOOLEAN MODE) ");
                params.put("keyword", filter.getKeyword() + "*");
            } else {
                sql.append("""
                AND (p.title LIKE CONCAT('%', :keyword, '%') 
                     OR p.content LIKE CONCAT('%', :keyword, '%') 
                     OR p.category LIKE CONCAT('%', :keyword, '%'))
            """);
                params.put("keyword", filter.getKeyword());
            }
        }

        // ✅ Filter theo tag
        if (filter.getTagSlug() != null && !filter.getTagSlug().isEmpty()) {
            sql.append("""
    AND EXISTS (
        SELECT 1
        FROM post_tags pt
        JOIN tags t ON t.id = pt.tag_id
        WHERE pt.post_id = p.id
          AND LOWER(t.slug) LIKE LOWER(CONCAT('%', :tagSlug, '%'))
    )
    """);
            params.put("tagSlug", filter.getTagSlug());
        }


        // ✅ filter theo major dùng EXISTS thay vì JOIN
        if (filter.getMajorSlug() != null && !filter.getMajorSlug().isEmpty()) {
            sql.append("""
    AND EXISTS (
        SELECT 1
        FROM users u2
        JOIN specializations s ON s.id = u2.specialization_id
        JOIN majors m ON m.id = s.major_id
        WHERE u2.id = p.user_id
          AND LOWER(m.slug) LIKE LOWER(CONCAT('%', :majorSlug, '%'))
    )
    """);
            params.put("majorSlug", filter.getMajorSlug());
        }


        // sort
        sql.append(" ORDER BY ");
        switch (filter.getSort()) {
            case "like" -> sql.append("(SELECT COUNT(*) FROM likes l WHERE l.post_id = p.id) DESC ");
            case "comment" -> sql.append("(SELECT COUNT(*) FROM comments c WHERE c.post_id = p.id) DESC ");
            case "hot" -> {
                if (useFulltext) {
                    sql.append("""
                    (MATCH(p.title, p.content, p.category) AGAINST(:keyword IN BOOLEAN MODE) * 3 +
                     (SELECT COUNT(*) FROM likes l WHERE l.post_id = p.id) * 2 +
                     (SELECT COUNT(*) FROM comments c WHERE c.post_id = p.id)) DESC
                """);
                } else {
                    sql.append("""
                    ((SELECT COUNT(*) FROM likes l WHERE l.post_id = p.id) * 2 +
                     (SELECT COUNT(*) FROM comments c WHERE c.post_id = p.id)) DESC
                """);
                }
            }
            default -> {
                if (useFulltext) {
                    sql.append(" score DESC, p.created_at DESC ");
                } else {
                    sql.append(" p.created_at DESC ");
                }
            }
        }

        System.out.println("🔍 SQL = " + sql);
        System.out.println("🔍 PARAMS = " + params);

        Query query = entityManager.createNativeQuery(sql.toString());
        params.forEach(query::setParameter);

        query.setFirstResult(filter.getPage() * filter.getSize());
        query.setMaxResults(filter.getSize());

        List<Object[]> results = query.getResultList();
        return results.stream().map(row -> {
            int i = 0;
            FulltextPostResponse res = new FulltextPostResponse();

            res.setId(row[i++].toString());
            res.setTitle((String) row[i++]);
            res.setContent((String) row[i++]);
            res.setSlug((String) row[i++]);
            res.setCategory((String) row[i++]);
            res.setThumbnailUrl((String) row[i++]);

            Object viewCountObj = row[i++];
            res.setViewCount(viewCountObj instanceof Number ? ((Number) viewCountObj).intValue() : 0);

            Object isPinnedObj = row[i++];
            res.setIsPinned(isPinnedObj instanceof Boolean
                    ? (Boolean) isPinnedObj
                    : (isPinnedObj instanceof Number && ((Number) isPinnedObj).intValue() == 1));

            res.setPostType(PostType.valueOf((String) row[i++]));
            res.setStatus(PostStatus.valueOf((String) row[i++]));
            res.setPublishedAt(toLocalDateTime(row[i++]));
            res.setCreatedAt(toLocalDateTime(row[i++]));
            res.setUpdatedAt(toLocalDateTime(row[i++]));

            FulltextPostResponse.AuthorDto author = new FulltextPostResponse.AuthorDto();
            Object authorIdObj = row[i++];
            author.setId(authorIdObj != null ? authorIdObj.toString() : null);
            author.setFullName((String) row[i++]);
            author.setProfileImageUrl((String) row[i++]);

            Object authorPostCountObj = row[i++];
            author.setPostCount(authorPostCountObj instanceof Number ? ((Number) authorPostCountObj).intValue() : 0);

            res.setAuthor(author);

            // ✅ New fields
            Object likeCountObj = row[i++];
            res.setLikeCount(likeCountObj instanceof Number ? ((Number) likeCountObj).intValue() : 0);

            Object commentCountObj = row[i++];
            res.setCommentCount(commentCountObj instanceof Number ? ((Number) commentCountObj).intValue() : 0);

            String tagsStr = (String) row[i++];
            if (tagsStr != null && !tagsStr.isEmpty()) {
                res.setTags(Arrays.asList(tagsStr.split(",\\s*")));
            } else {
                res.setTags(Collections.emptyList());
            }


            Object scoreObj = row[i];
            res.setScore(scoreObj instanceof Number ? ((Number) scoreObj).doubleValue() : null);

            return res;
        }).toList();
    }

    private LocalDateTime toLocalDateTime(Object obj) {
        if (obj instanceof Timestamp ts) {
            return ts.toLocalDateTime();
        } else if (obj instanceof java.sql.Date d) {
            return d.toLocalDate().atStartOfDay();
        }
        return null;
    }
}


//package com.beeknowledge.core.user.search.fulltext.repository;
//
//import com.beeknowledge.core.user.search.fulltext.dto.FulltextPostResponse;
//import com.beeknowledge.model.enums.PostStatus;
//import com.beeknowledge.model.enums.PostType;
//import jakarta.persistence.EntityManager;
//import jakarta.persistence.PersistenceContext;
//import jakarta.persistence.Query;
//import org.springframework.stereotype.Repository;
//
//import java.time.LocalDateTime;
//import java.util.ArrayList;
//import java.util.List;
//import java.util.UUID;
//
//@Repository
//public class PostFulltextRepository {
//
//    @PersistenceContext
//    private EntityManager entityManager;
//
//    public List<FulltextPostResponse> searchPosts(String keyword, int page, int size) {
//        boolean useFulltext = keyword.length() >= 3;
//
//        String sql = """
//            SELECT p.id AS id, p.title, p.slug, p.category, p.thumbnail_url, p.view_count,
//                   p.is_pinned, p.post_type, p.status, p.published_at, p.created_at, p.updated_at,
//                   u.id AS author_id, u.full_name AS author_name, u.profile_image_url AS author_profile_image_url,
//                   %s AS score
//            FROM posts p
//            JOIN users u ON p.user_id = u.id
//            WHERE p.deleted_at IS NULL
//              AND p.status = 'PUBLISHED'
//              %s
//            ORDER BY score DESC
//            LIMIT :offset, :limit
//        """;
//
//        String scoreExpr;
//        String whereExpr;
//
//        if (useFulltext) {
//            // Fulltext cho keyword >= 3 ký tự
//            scoreExpr = "MATCH(p.title, p.content, p.category) AGAINST(:keyword IN BOOLEAN MODE)";
//            whereExpr = "AND MATCH(p.title, p.content, p.category) AGAINST(:keyword IN BOOLEAN MODE)";
//        } else {
//            // fallback LIKE cho keyword < 3 ký tự
//            scoreExpr = "0"; // Không dùng fulltext score
//            whereExpr = "AND (p.title LIKE CONCAT('%', :keyword, '%') OR p.content LIKE CONCAT('%', :keyword, '%') OR p.category LIKE CONCAT('%', :keyword, '%'))";
//        }
//
//        sql = String.format(sql, scoreExpr, whereExpr);
//
//        Query query = entityManager.createNativeQuery(sql);
//        query.setParameter("keyword", keyword);
//        query.setParameter("offset", page * size);
//        query.setParameter("limit", size);
//
//        List<Object[]> rows = query.getResultList();
//        List<FulltextPostResponse> result = new ArrayList<>();
//
//        for (Object[] row : rows) {
//            FulltextPostResponse dto = new FulltextPostResponse();
//            dto.setId((String) row[0]);
//            dto.setTitle((String) row[1]);
//            dto.setSlug((String) row[2]);
//            dto.setCategory((String) row[3]);
//            dto.setThumbnailUrl((String) row[4]);
//            dto.setViewCount(row[5] != null ? ((Number) row[5]).intValue() : 0);
//            dto.setIsPinned(row[6] != null ? (Boolean) row[6] : false);
//            dto.setPostType(row[7] != null ? PostType.valueOf((String) row[7]) : null);
//            dto.setStatus(row[8] != null ? PostStatus.valueOf((String) row[8]) : null);
//            dto.setPublishedAt(row[9] != null ? ((java.sql.Timestamp) row[9]).toLocalDateTime() : null);
//            dto.setCreatedAt(row[10] != null ? ((java.sql.Timestamp) row[10]).toLocalDateTime() : null);
//            dto.setUpdatedAt(row[11] != null ? ((java.sql.Timestamp) row[11]).toLocalDateTime() : null);
//            dto.setAuthorId((String) row[12]);
//            dto.setAuthorName((String) row[13]);
//            dto.setAuthorProfileImageUrl((String) row[14]);
//            dto.setScore(row[15] != null ? ((Number) row[15]).doubleValue() : null);
//
//            result.add(dto);
//        }
//
//        return result;
//    }
//}
