package com.beeknowledge.core.client.controller.user;

import com.beeknowledge.model.dto.response.client.common.ApiResponse;
import com.beeknowledge.entity.Tag;
import com.beeknowledge.core.client.service.user.TopicService;
import io.swagger.v3.oas.annotations.Operation;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/topics")
@RequiredArgsConstructor
@io.swagger.v3.oas.annotations.tags.Tag(name = "Topics", description = "APIs chọn chủ đề quan tâm")
public class TopicController {

    private final TopicService topicService;

    @GetMapping
    @Operation(summary = "Lấy tất cả tags để user chọn")
    public ResponseEntity<ApiResponse<List<Tag>>> getAllTopics() {
        List<Tag> tags = topicService.getAllAvailableTags();
        return ResponseEntity.ok(ApiResponse.success(tags));
    }

    @PostMapping("/save")
    @Operation(summary = "Lưu danh sách tags user chọn")
    public ResponseEntity<ApiResponse<Void>> saveUserTopics(@RequestBody SaveTopicsRequest request) {
        topicService.saveUserTopics(request.userId(), request.tagIds());
        return ResponseEntity.ok(ApiResponse.success("Topics saved successfully"));
    }

    @GetMapping("/user/{userId}")
    @Operation(summary = "Lấy topics user đã chọn")
    public ResponseEntity<ApiResponse<List<Tag>>> getUserTopics(@PathVariable UUID userId) {
        List<Tag> tags = topicService.getUserTopics(userId);
        return ResponseEntity.ok(ApiResponse.success(tags));
    }

    @PostMapping("/add")
    @Operation(summary = "Thêm 1 topic vào danh sách")
    public ResponseEntity<ApiResponse<Void>> addTopic(@RequestBody TopicActionRequest request) {
        topicService.addTopicToUser(request.userId(), request.tagId());
        return ResponseEntity.ok(ApiResponse.success("Topic added"));
    }

    @DeleteMapping("/remove")
    @Operation(summary = "Xóa 1 topic khỏi danh sách")
    public ResponseEntity<ApiResponse<Void>> removeTopic(@RequestBody TopicActionRequest request) {
        topicService.removeTopicFromUser(request.userId(), request.tagId());
        return ResponseEntity.ok(ApiResponse.success("Topic removed"));
    }

    public record SaveTopicsRequest(UUID userId, List<Integer> tagIds) {}
    public record TopicActionRequest(UUID userId, Integer tagId) {}
}
