package com.beeknowledge.core.user.search.fulltext.repository;

import com.beeknowledge.core.user.search.fulltext.dto.FulltextUserResponse;
import com.beeknowledge.core.user.search.fulltext.model.UserSearchFilter;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
@RequiredArgsConstructor
public class UserFulltextRepository {

    private final EntityManager entityManager;

    public List<FulltextUserResponse> searchUsers(UserSearchFilter filter) {
        StringBuilder sql = new StringBuilder();
        Map<String, Object> params = new HashMap<>();

        boolean hasKeyword = filter.getKeyword() != null && !filter.getKeyword().isEmpty();
        boolean useFulltext = hasKeyword && filter.getKeyword().length() >= 3;

        // Base SELECT
        sql.append("""
            SELECT 
                u.id,
                u.email,
                u.full_name,
                u.mssv,
                u.phone_number,
                u.bio,
                u.profile_image_url,
                u.role,
                u.total_points,
                u.created_at,
                u.profile_completed_at,
        """);

        // Tính điểm score
        if (useFulltext) {
            sql.append(" MATCH(u.full_name, u.email, u.bio) AGAINST(:keyword IN BOOLEAN MODE) AS score ");
        } else if (hasKeyword) {
            sql.append(" 0 AS score ");
        } else {
            sql.append(" NULL AS score ");
        }

        sql.append("""
            FROM users u
        """);

        // Nếu filter theo tag → join user_tags và tags
        if (filter.getTagSlug() != null && !filter.getTagSlug().isEmpty()) {
            sql.append("""
                JOIN user_tags ut ON ut.user_id = u.id
                JOIN tags t ON t.id = ut.tag_id
            """);
        }

        // Nếu filter theo major → join specialization → major
        if (filter.getMajorSlug() != null && !filter.getMajorSlug().isEmpty()) {
            sql.append("""
                JOIN specializations s ON s.id = u.specialization_id
                JOIN majors m ON m.id = s.major_id
            """);
        }

        // WHERE
        sql.append(" WHERE u.deleted_at IS NULL AND u.is_banned = FALSE ");

        // fulltext hoặc LIKE search
        if (hasKeyword) {
            if (useFulltext) {
                sql.append(" AND MATCH(u.full_name, u.email, u.bio) AGAINST(:keyword IN BOOLEAN MODE) ");
                params.put("keyword", filter.getKeyword() + "*");
            } else {
                sql.append("""
                    AND (u.full_name LIKE CONCAT('%', :keyword, '%') 
                         OR u.email LIKE CONCAT('%', :keyword, '%') 
                         OR u.bio LIKE CONCAT('%', :keyword, '%'))
                """);
                params.put("keyword", filter.getKeyword());
            }
        }

        // filter theo tag
        if (filter.getTagSlug() != null && !filter.getTagSlug().isEmpty()) {
            sql.append(" AND t.slug = :tagSlug ");
            params.put("tagSlug", filter.getTagSlug());
        }

        // filter theo major
        if (filter.getMajorSlug() != null && !filter.getMajorSlug().isEmpty()) {
            sql.append(" AND m.slug = :majorSlug ");
            params.put("majorSlug", filter.getMajorSlug());
        }

        // sort
        sql.append(" ORDER BY ");
        switch (filter.getSort()) {
            case "follower" -> sql.append("(SELECT COUNT(*) FROM followers f WHERE f.following_id = u.id) DESC ");
            case "newest" -> sql.append("u.created_at DESC ");
            default -> {
                if (useFulltext) {
                    sql.append(" score DESC, u.created_at DESC ");
                } else {
                    sql.append(" u.created_at DESC ");
                }
            }
        }

        // Paging
        Query query = entityManager.createNativeQuery(sql.toString());
        params.forEach(query::setParameter);
        query.setFirstResult(filter.getPage() * filter.getSize());
        query.setMaxResults(filter.getSize());

        // mapping
        List<Object[]> results = query.getResultList();
        return results.stream().map(row -> {
            int i = 0;
            FulltextUserResponse res = new FulltextUserResponse();
            res.setId(row[i++].toString());
            res.setEmail((String) row[i++]);
            res.setFullName((String) row[i++]);
            res.setMssv((String) row[i++]);
            res.setPhoneNumber((String) row[i++]);
            res.setBio((String) row[i++]);
            res.setProfileImageUrl((String) row[i++]);
            res.setRole((String) row[i++]);
            Object totalPointsObj = row[i++];
            res.setTotalPoints(totalPointsObj instanceof Number ? ((Number) totalPointsObj).intValue() : 0);
            res.setCreatedAt(toLocalDateTime(row[i++]));
            res.setProfileCompletedAt(toLocalDateTime(row[i++]));
            Object scoreObj = row[i];
            res.setScore(scoreObj instanceof Number ? ((Number) scoreObj).doubleValue() : null);
            return res;
        }).toList();
    }

    private LocalDateTime toLocalDateTime(Object obj) {
        if (obj == null) return null;
        if (obj instanceof Timestamp ts) return ts.toLocalDateTime();
        if (obj instanceof java.util.Date d) return new Timestamp(d.getTime()).toLocalDateTime();
        return null;
    }
}


//package com.beeknowledge.core.user.search.fulltext.repository;
//
//import com.beeknowledge.core.user.search.fulltext.dto.FulltextUserResponse;
//import jakarta.persistence.EntityManager;
//import jakarta.persistence.PersistenceContext;
//import jakarta.persistence.Query;
//import org.springframework.stereotype.Repository;
//
//import java.util.ArrayList;
//import java.util.List;
//@Repository
//public class UserFulltextRepository {
//
//    @PersistenceContext
//    private EntityManager entityManager;
//
//    public List<FulltextUserResponse> searchUsers(String keyword, int page, int size) {
//        boolean useFulltext = keyword.length() >= 3;
//
//        String sql = """
//            SELECT u.id AS id, u.email, u.full_name, u.mssv, u.phone_number, u.bio,
//                   u.profile_image_url, u.role, u.total_points, u.created_at, u.profile_completed_at,
//                   %s AS score
//            FROM users u
//            WHERE u.deleted_at IS NULL
//              AND u.is_banned = false
//              AND %s
//            ORDER BY score DESC
//            LIMIT :offset, :limit
//        """;
//
//        String scoreExpr;
//        String whereExpr;
//
//        if (useFulltext) {
//            scoreExpr = "MATCH(u.full_name, u.email, u.bio) AGAINST(:keyword IN BOOLEAN MODE)";
//            whereExpr = "MATCH(u.full_name, u.email, u.bio) AGAINST(:keyword IN BOOLEAN MODE)";
//        } else {
//            scoreExpr = "0";
//            whereExpr = "u.full_name LIKE CONCAT('%', :keyword, '%') " +
//                    "OR u.email LIKE CONCAT('%', :keyword, '%') " +
//                    "OR u.bio LIKE CONCAT('%', :keyword, '%')";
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
//        List<FulltextUserResponse> result = new ArrayList<>();
//
//        for (Object[] row : rows) {
//            FulltextUserResponse dto = new FulltextUserResponse();
//            dto.setId((String) row[0]);
//            dto.setEmail((String) row[1]);
//            dto.setFullName((String) row[2]);
//            dto.setMssv((String) row[3]);
//            dto.setPhoneNumber((String) row[4]);
//            dto.setBio((String) row[5]);
//            dto.setProfileImageUrl((String) row[6]);
//            dto.setRole((String) row[7]);
//            dto.setTotalPoints(row[8] != null ? ((Number) row[8]).intValue() : 0);
//            dto.setCreatedAt(row[9] != null ? ((java.sql.Timestamp) row[9]).toLocalDateTime() : null);
//            dto.setProfileCompletedAt(row[10] != null ? ((java.sql.Timestamp) row[10]).toLocalDateTime() : null);
//            dto.setScore(row[11] != null ? ((Number) row[11]).doubleValue() : null);
//
//            result.add(dto);
//        }
//
//        return result;
//    }
//}
