package com.beeknowledge.core.user.search.filter.repository;

import com.beeknowledge.entity.Post;
import org.springframework.data.jpa.domain.Specification;

import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.JoinType;

/**
 * Bộ lọc (Specification) cho tìm kiếm bài viết.
 * Hỗ trợ: tìm theo từ khóa, chuyên ngành, tag.
 */
public class SearchPostSpecifications {

    /**
     * 🔍 Tìm kiếm theo từ khóa trong tiêu đề hoặc nội dung bài viết.
     */
    public static Specification<Post> hasKeyword(String keyword) {
        return (root, query, builder) -> {
            if (keyword == null || keyword.trim().isEmpty()) {
                return builder.conjunction();
            }

            String likePattern = "%" + keyword.toLowerCase() + "%";

            return builder.or(
                    builder.like(builder.lower(root.get("title")), likePattern),
                    builder.like(builder.lower(root.get("content")), likePattern)
            );
        };
    }

    /**
     * 🎓 Lọc theo chuyên ngành của người đăng bài (User → Major → majorName)
     */
    public static Specification<Post> hasMajor(String majorName) {
        return (root, query, builder) -> {
            if (majorName == null || majorName.trim().isEmpty()) {
                return builder.conjunction();
            }

            // join: post → user → specialization → major
            Join<Object, Object> userJoin = root.join("user", JoinType.LEFT);
            Join<Object, Object> specializationJoin = userJoin.join("specialization", JoinType.LEFT);
            Join<Object, Object> majorJoin = specializationJoin.join("major", JoinType.LEFT);

            return builder.like(
                    builder.lower(majorJoin.get("name")),
                    "%" + majorName.toLowerCase() + "%"
            );
        };
    }


    /**
     * 🏷️ Lọc theo tên tag (Post → PostTag → Tag)
     */
    public static Specification<Post> hasTag(String tagName) {
        return (root, query, builder) -> {
            if (tagName == null || tagName.trim().isEmpty()) {
                return builder.conjunction();
            }

            // join postTags → tag
            Join<Object, Object> postTagJoin = root.join("postTags", JoinType.LEFT);
            Join<Object, Object> tagJoin = postTagJoin.join("tag", JoinType.LEFT);

            return builder.like(
                    builder.lower(tagJoin.get("name")),
                    "%" + tagName.toLowerCase() + "%"
            );
        };
    }

    /**
     * ⚡ (Tuỳ chọn) Kết hợp nhiều điều kiện
     * Dùng cho service/controller để build query linh hoạt.
     */
    public static Specification<Post> buildFilters(String keyword, String majorName, String tagName) {
        return Specification
                .where(hasKeyword(keyword))
                .and(hasMajor(majorName))
                .and(hasTag(tagName));
    }
}





//package com.beeknowledge.core.user.search.filter.repository;
//
//import com.beeknowledge.model.entity.Post;
//import org.springframework.data.jpa.domain.Specification;
//
//public class SearchPostSpecifications {
//
//    public static Specification<Post> hasKeyword(String keyword) {
//        return (root, query, builder) -> {
//            if (keyword == null || keyword.isEmpty()) {
//                return builder.conjunction();
//            }
//            return builder.like(
//                    builder.lower(root.get("content").as(String.class)),
//                    "%" + keyword.toLowerCase() + "%"
//            );
//        };
//    }
//
//    public static Specification<Post> hasTag(String tagName) {
//        return (root, query, builder) -> {
//            if (tagName == null || tagName.isEmpty()) {
//                return builder.conjunction();
//            }
//            return builder.like(
//                    builder.lower(root.join("tag").get("tagName")),
//                    "%" + tagName.toLowerCase() + "%"
//            );
//        };
//    }
//
//    public static Specification<Post> hasMajor(String majorName) {
//        return (root, query, builder) -> {
//            if (majorName == null || majorName.isEmpty()) {
//                return builder.conjunction();
//            }
//            return builder.like(
//                    builder.lower(root.join("userID").join("major").get("majorName")),
//                    "%" + majorName.toLowerCase() + "%"
//            );
//        };
//    }
//}
