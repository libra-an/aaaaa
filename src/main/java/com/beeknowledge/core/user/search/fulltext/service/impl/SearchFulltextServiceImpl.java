package com.beeknowledge.core.user.search.fulltext.service.impl;

import com.beeknowledge.core.user.search.fulltext.dto.*;
import com.beeknowledge.core.user.search.fulltext.model.*;
import com.beeknowledge.core.user.search.fulltext.repository.*;
import com.beeknowledge.core.user.search.fulltext.service.SearchFulltextService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class SearchFulltextServiceImpl implements SearchFulltextService {

    private final PostFulltextRepository postFulltextRepository;
    private final UserFulltextRepository userFulltextRepository;
    private final TagFulltextRepository tagFulltextRepository;
    private final MajorFulltextRepository majorFulltextRepository;

    /**
     * Search toàn bộ (posts, users, tags, majors)
     */
    @Override
    public FulltextSearchResult searchAll(String keyword, String tagSlug, String majorSlug, String sort, int page, int size) {
        // build filter cho từng loại
        PostSearchFilter postFilter = PostSearchFilter.builder()
                .keyword(keyword)
                .tagSlug(tagSlug)
                .majorSlug(majorSlug)
                .sort(sort != null ? sort : "hot")
                .page(page)
                .size(size)
                .build();

        UserSearchFilter userFilter = UserSearchFilter.builder()
                .keyword(keyword)
                .tagSlug(tagSlug)
                .majorSlug(majorSlug)
                .sort(sort != null ? sort : "follower")
                .page(page)
                .size(size)
                .build();

        TagSearchFilter tagFilter = TagSearchFilter.builder()
                .keyword(keyword)
                .majorSlug(majorSlug)
                .tagSlug(tagSlug)
                .sort(sort != null ? sort : "post_count")
                .page(page)
                .size(size)
                .build();

        MajorSearchFilter majorFilter = MajorSearchFilter.builder()
                .keyword(keyword)
                .majorSlug(majorSlug)
                .sort(sort != null ? sort : "popularity")
                .page(page)
                .size(size)
                .build();

        // chạy song song cho nhanh (nếu server hỗ trợ multi-thread)
        CompletableFuture<List<FulltextPostResponse>> postsFuture =
                CompletableFuture.supplyAsync(() -> postFulltextRepository.searchPosts(postFilter));

        CompletableFuture<List<FulltextUserResponse>> usersFuture =
                CompletableFuture.supplyAsync(() -> userFulltextRepository.searchUsers(userFilter));

        CompletableFuture<List<FulltextTagResponse>> tagsFuture =
                CompletableFuture.supplyAsync(() -> tagFulltextRepository.searchTags(tagFilter));

        CompletableFuture<List<FulltextMajorResponse>> majorsFuture =
                CompletableFuture.supplyAsync(() -> majorFulltextRepository.searchMajors(majorFilter));

        CompletableFuture.allOf(postsFuture, usersFuture, tagsFuture, majorsFuture).join();

        try {
            FulltextSearchResult result = new FulltextSearchResult();
            result.setPosts(postsFuture.get());
            result.setUsers(usersFuture.get());
            result.setTags(tagsFuture.get());
            result.setMajors(majorsFuture.get());
            return result;
        } catch (Exception e) {
            throw new RuntimeException("Error executing fulltext search", e);
        }
    }

    /**
     * Search theo từng tab cụ thể
     */
    @Override
    public FulltextSearchResult searchByType(String type, String keyword, String tagSlug, String majorSlug, String sort, int page, int size) {
        FulltextSearchResult result = new FulltextSearchResult();

        switch (type.toLowerCase()) {
            case "post" -> result.setPosts(postFulltextRepository.searchPosts(
                    PostSearchFilter.builder()
                            .keyword(keyword)
                            .tagSlug(tagSlug)
                            .majorSlug(majorSlug)
                            .sort(sort != null ? sort : "hot")
                            .page(page)
                            .size(size)
                            .build()
            ));

            case "user" -> result.setUsers(userFulltextRepository.searchUsers(
                    UserSearchFilter.builder()
                            .keyword(keyword)
                            .tagSlug(tagSlug)
                            .majorSlug(majorSlug)
                            .sort(sort != null ? sort : "follower")
                            .page(page)
                            .size(size)
                            .build()
            ));

            case "tag" -> result.setTags(tagFulltextRepository.searchTags(
                    TagSearchFilter.builder()
                            .keyword(keyword)
                            .majorSlug(majorSlug)
                            .tagSlug(tagSlug)
                            .sort(sort != null ? sort : "post_count")
                            .page(page)
                            .size(size)
                            .build()
            ));

            case "major" -> result.setMajors(majorFulltextRepository.searchMajors(
                    MajorSearchFilter.builder()
                            .keyword(keyword)
                            .majorSlug(majorSlug)
                            .sort(sort != null ? sort : "popularity")
                            .page(page)
                            .size(size)
                            .build()
            ));

            default -> throw new IllegalArgumentException("Invalid search type: " + type);
        }

        return result;
    }
}



//package com.beeknowledge.core.user.search.fulltext.service.impl;
//
//import com.beeknowledge.core.user.search.fulltext.dto.FulltextMajorResponse;
//import com.beeknowledge.core.user.search.fulltext.dto.FulltextPostResponse;
//import com.beeknowledge.core.user.search.fulltext.dto.FulltextSearchResult;
//import com.beeknowledge.core.user.search.fulltext.dto.FulltextTagResponse;
//import com.beeknowledge.core.user.search.fulltext.dto.FulltextUserResponse;
//import com.beeknowledge.core.user.search.fulltext.repository.MajorFulltextRepository;
//import com.beeknowledge.core.user.search.fulltext.repository.PostFulltextRepository;
//import com.beeknowledge.core.user.search.fulltext.repository.TagFulltextRepository;
//import com.beeknowledge.core.user.search.fulltext.repository.UserFulltextRepository;
//import com.beeknowledge.core.user.search.fulltext.service.SearchFulltextService;
//import jakarta.persistence.EntityManager;
//import jakarta.persistence.PersistenceContext;
//import lombok.RequiredArgsConstructor;
//
//import org.springframework.stereotype.Service;
//
//import java.util.*;
//
//
//@Service
//@RequiredArgsConstructor
//public class SearchFulltextServiceImpl implements SearchFulltextService {
//
//    @PersistenceContext
//    private EntityManager entityManager;
//
//    private final PostFulltextRepository postRepo;
//    private final UserFulltextRepository userRepo;
//    private final TagFulltextRepository tagRepo;
//    private final MajorFulltextRepository majorRepo;
//
//    @Override
//    public FulltextSearchResult searchFullText(String keyword, int page, int size) {
//        FulltextSearchResult result = new FulltextSearchResult();
//
//        List<FulltextPostResponse> posts = postRepo.searchPosts(keyword, page, size);
//        List<FulltextUserResponse> users = userRepo.searchUsers(keyword, page, size);
//        List<FulltextTagResponse> tags = tagRepo.searchTags(keyword, page, size);
//        List<FulltextMajorResponse> majors = majorRepo.searchMajors(keyword, page, size);
//
//        result.setPosts(posts);
//        result.setUsers(users);
//        result.setTags(tags);
//        result.setMajors(majors);
//
//        return result;
//    }
//}