package com.beeknowledge.core.user.search.fulltext.repository;

import com.beeknowledge.core.user.search.fulltext.dto.FulltextMajorResponse;
import com.beeknowledge.core.user.search.fulltext.model.MajorSearchFilter;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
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
public class MajorFulltextRepository {

    private final EntityManager entityManager;

    public List<FulltextMajorResponse> searchMajors(MajorSearchFilter filter) {
        StringBuilder sql = new StringBuilder();
        Map<String, Object> params = new HashMap<>();

        boolean hasKeyword = filter.getKeyword() != null && !filter.getKeyword().isEmpty();
        boolean useFulltext = hasKeyword && filter.getKeyword().length() >= 3;

        sql.append("""
            SELECT 
                m.id,
                m.name,
                m.slug,
                m.created_at,
                m.updated_at,
        """);

        // ✅ Score column
        if (useFulltext) {
            sql.append(" MATCH(m.name, m.slug) AGAINST(:keyword IN BOOLEAN MODE) AS score ");
        } else if (hasKeyword) {
            sql.append(" 0 AS score ");
        } else {
            sql.append(" NULL AS score ");
        }

        sql.append("""
            FROM majors m
            WHERE 1=1
        """);

        // ✅ filter theo slug
//        if (filter.getMajorSlug() != null && !filter.getMajorSlug().isEmpty()) {
//            sql.append(" AND m.slug = :majorSlug ");
//            params.put("majorSlug", filter.getMajorSlug());
//        }
        if (filter.getMajorSlug() != null && !filter.getMajorSlug().isEmpty()) {
            sql.append(" AND LOWER(m.slug) LIKE LOWER(CONCAT('%', :majorSlug, '%')) ");
            params.put("majorSlug", filter.getMajorSlug());
        }

        // nếu ko có keyword
        if ((filter.getKeyword() == null || filter.getKeyword().isEmpty())
                && filter.getMajorSlug() != null && !filter.getMajorSlug().isEmpty()) {
            sql.append(" AND LOWER(m.slug) = LOWER(:majorSlug) ");
            params.put("majorSlug", filter.getMajorSlug());
        }



        // ✅ fulltext hoặc LIKE search
        if (hasKeyword) {
            if (useFulltext) {
                sql.append(" AND MATCH(m.name, m.slug) AGAINST(:keyword IN BOOLEAN MODE) ");
                params.put("keyword", filter.getKeyword() + "*");
            } else {
                sql.append("""
                    AND (m.name LIKE CONCAT('%', :keyword, '%')
                         OR m.slug LIKE CONCAT('%', :keyword, '%'))
                """);
                params.put("keyword", filter.getKeyword());
            }
        }

        // ✅ sort
        sql.append(" ORDER BY ");
        switch (filter.getSort()) {
            case "name" -> sql.append("m.name ASC ");
            case "popularity" -> sql.append("""
                (SELECT COUNT(*) 
                 FROM users u 
                 JOIN specializations s ON s.id = u.specialization_id 
                 WHERE s.major_id = m.id) DESC
            """);
            default -> {
                if (useFulltext) {
                    sql.append(" score DESC, m.created_at DESC ");
                } else {
                    sql.append(" m.created_at DESC ");
                }
            }
        }

        Query query = entityManager.createNativeQuery(sql.toString());
        params.forEach(query::setParameter);

        // ✅ paging
        query.setFirstResult(filter.getPage() * filter.getSize());
        query.setMaxResults(filter.getSize());

        // ✅ mapping
        List<Object[]> results = query.getResultList();

        return results.stream().map(row -> {
            int i = 0;
            FulltextMajorResponse res = new FulltextMajorResponse();
            res.setId(((Number) row[i++]).intValue());
            res.setName((String) row[i++]);
            res.setSlug((String) row[i++]);

            Timestamp created = (Timestamp) row[i++];
            Timestamp updated = (Timestamp) row[i++];
            res.setCreatedAt(toLocalDateTime(created));
            res.setUpdatedAt(toLocalDateTime(updated));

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
//import com.beeknowledge.core.user.search.fulltext.dto.FulltextMajorResponse;
//import jakarta.persistence.EntityManager;
//import jakarta.persistence.PersistenceContext;
//import jakarta.persistence.Query;
//import org.springframework.stereotype.Repository;
//import java.util.ArrayList;
//import java.util.List;
//
//@Repository
//public class MajorFulltextRepository {
//
//    @PersistenceContext
//    private EntityManager entityManager;
//
//    public List<FulltextMajorResponse> searchMajors(String keyword, int page, int size) {
//        boolean useFulltext = keyword.length() >= 3;
//
//        String sql = """
//            SELECT m.id, m.name, m.slug, m.created_at, m.updated_at, %s AS score
//            FROM majors m
//            WHERE %s
//            ORDER BY score DESC
//            LIMIT :offset, :limit
//        """;
//
//        String scoreExpr;
//        String whereExpr;
//
//        if (useFulltext) {
//            scoreExpr = "MATCH(m.name) AGAINST(:keyword IN BOOLEAN MODE)";
//            whereExpr = "MATCH(m.name) AGAINST(:keyword IN BOOLEAN MODE)";
//        } else {
//            scoreExpr = "0";
//            whereExpr = "m.name LIKE CONCAT('%', :keyword, '%')";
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
//        List<FulltextMajorResponse> result = new ArrayList<>();
//
//        for (Object[] row : rows) {
//            FulltextMajorResponse dto = new FulltextMajorResponse();
//            dto.setId(((Number) row[0]).intValue());
//            dto.setName((String) row[1]);
//            dto.setSlug((String) row[2]);
//            dto.setCreatedAt(row[3] != null ? ((java.sql.Timestamp) row[3]).toLocalDateTime() : null);
//            dto.setUpdatedAt(row[4] != null ? ((java.sql.Timestamp) row[4]).toLocalDateTime() : null);
//            dto.setScore(row[5] != null ? ((Number) row[5]).doubleValue() : null);
//            result.add(dto);
//        }
//        return result;
//    }
//}

