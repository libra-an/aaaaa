package com.beeknowledge.core.user.search.fulltext.repository;

import com.beeknowledge.core.user.search.fulltext.dto.FulltextTagResponse;
import com.beeknowledge.core.user.search.fulltext.model.TagSearchFilter;
import jakarta.persistence.EntityManager;
import jakarta.persistence.Query;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Repository
@RequiredArgsConstructor
public class TagFulltextRepository {

    private final EntityManager entityManager;

    public List<FulltextTagResponse> searchTags(TagSearchFilter filter) {
        StringBuilder sql = new StringBuilder();
        Map<String, Object> params = new HashMap<>();

        boolean hasKeyword = filter.getKeyword() != null && !filter.getKeyword().isEmpty();
        boolean useFulltext = hasKeyword && filter.getKeyword().length() >= 3;

        sql.append("""
            SELECT 
                t.id,
                t.name,
                t.slug,
                t.icon_url,
                t.description,
        """);

        // ✅ score column
        if (useFulltext) {
            sql.append(" MATCH(t.name, t.description, t.slug) AGAINST(:keyword IN BOOLEAN MODE) AS score ");
        } else if (hasKeyword) {
            sql.append(" 0 AS score ");
        } else {
            sql.append(" NULL AS score ");
        }

        sql.append(" FROM tags t ");

        // ✅ join khi có majorSlug
        if (filter.getMajorSlug() != null && !filter.getMajorSlug().isEmpty()) {
            sql.append("""
                JOIN user_tags ut ON ut.tag_id = t.id
                JOIN users u ON u.id = ut.user_id
                JOIN specializations s ON s.id = u.specialization_id
                JOIN majors m ON m.id = s.major_id
            """);
        }

        sql.append(" WHERE 1=1 ");

        // ✅ keyword condition
        if (hasKeyword) {
            if (useFulltext) {
                sql.append(" AND MATCH(t.name, t.description, t.slug) AGAINST(:keyword IN BOOLEAN MODE) ");
                params.put("keyword", filter.getKeyword() + "*");
            } else {
                sql.append("""
                    AND (t.name LIKE CONCAT('%', :keyword, '%')
                         OR t.description LIKE CONCAT('%', :keyword, '%')
                         OR t.slug LIKE CONCAT('%', :keyword, '%'))
                """);
                params.put("keyword", filter.getKeyword());
            }
        }

        // ✅ tagSlug filter
//        if (filter.getTagSlug() != null && !filter.getTagSlug().isEmpty()) {
//            sql.append(" AND t.slug = :tagSlug ");
//            params.put("tagSlug", filter.getTagSlug());
//        }
        if (filter.getTagSlug() != null && !filter.getTagSlug().isEmpty()) {
            if (filter.getKeyword() != null && !filter.getKeyword().isEmpty()) {
                sql.append(" AND LOWER(t.slug) LIKE LOWER(CONCAT('%', :tagSlug, '%')) ");
            } else {
                sql.append(" AND LOWER(t.slug) = LOWER(:tagSlug) ");
            }
            params.put("tagSlug", filter.getTagSlug());
        }





        // ✅ majorSlug filter
        if (filter.getMajorSlug() != null && !filter.getMajorSlug().isEmpty()) {
            sql.append(" AND m.slug = :majorSlug ");
            params.put("majorSlug", filter.getMajorSlug());
        }

        // ✅ sort
        sql.append(" ORDER BY ");
        switch (filter.getSort()) {
            case "post_count" -> sql.append("""
                (SELECT COUNT(*) FROM post_tags pt WHERE pt.tag_id = t.id) DESC
            """);
            case "name" -> sql.append(" t.name ASC ");
            default -> {
                if (useFulltext) {
                    sql.append(" score DESC, t.name ASC ");
                } else {
                    sql.append(" t.name ASC ");
                }
            }
        }

        // ✅ create query & set params
        Query query = entityManager.createNativeQuery(sql.toString());
        params.forEach(query::setParameter);

        // ✅ pagination
        query.setFirstResult(filter.getPage() * filter.getSize());
        query.setMaxResults(filter.getSize());

        // ✅ map results
        List<Object[]> results = query.getResultList();

        return results.stream().map(row -> {
            int i = 0;
            FulltextTagResponse res = new FulltextTagResponse();
            res.setId(((Number) row[i++]).intValue());
            res.setName((String) row[i++]);
            res.setSlug((String) row[i++]);
            res.setIconUrl((String) row[i++]);
            res.setDescription((String) row[i++]);
            Object scoreObj = row[i];
            res.setScore(scoreObj != null ? ((Number) scoreObj).doubleValue() : null);
            return res;
        }).toList();
    }
}


//package com.beeknowledge.core.user.search.fulltext.repository;
//
//import com.beeknowledge.core.user.search.fulltext.dto.FulltextTagResponse;
//import jakarta.persistence.EntityManager;
//import jakarta.persistence.PersistenceContext;
//import jakarta.persistence.Query;
//import org.springframework.stereotype.Repository;
//
//import java.util.ArrayList;
//import java.util.List;
//@Repository
//public class TagFulltextRepository {
//
//    @PersistenceContext
//    private EntityManager entityManager;
//
//    public List<FulltextTagResponse> searchTags(String keyword, int page, int size) {
//        boolean useFulltext = keyword.length() >= 3;
//
//        String sql = """
//            SELECT t.id, t.name, t.slug, t.icon_url, t.description, %s AS score
//            FROM tags t
//            WHERE %s
//            ORDER BY score DESC
//            LIMIT :offset, :limit
//        """;
//
//        String scoreExpr;
//        String whereExpr;
//
//        if (useFulltext) {
//            scoreExpr = "MATCH(t.name, t.description) AGAINST(:keyword IN BOOLEAN MODE)";
//            whereExpr = "MATCH(t.name, t.description) AGAINST(:keyword IN BOOLEAN MODE)";
//        } else {
//            scoreExpr = "0";
//            whereExpr = "t.name LIKE CONCAT('%', :keyword, '%') OR t.description LIKE CONCAT('%', :keyword, '%')";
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
//        List<FulltextTagResponse> result = new ArrayList<>();
//
//        for (Object[] row : rows) {
//            FulltextTagResponse dto = new FulltextTagResponse();
//            dto.setId(((Number) row[0]).intValue());
//            dto.setName((String) row[1]);
//            dto.setSlug((String) row[2]);
//            dto.setIconUrl((String) row[3]);
//            dto.setDescription((String) row[4]);
//            dto.setScore(row[5] != null ? ((Number) row[5]).doubleValue() : null);
//
//            result.add(dto);
//        }
//
//        return result;
//    }
//}
