package com.beeknowledge.core.client.controller.common;

import com.beeknowledge.model.dto.response.client.common.ApiResponse;
import com.beeknowledge.entity.Campus;
import com.beeknowledge.entity.Course;
import com.beeknowledge.entity.Major;
import com.beeknowledge.entity.Specialization;
import com.beeknowledge.core.client.service.common.MasterDataService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/master-data")
@RequiredArgsConstructor
@Tag(name = "Master Data", description = "APIs lấy dữ liệu chung (Major, Campus, Course, Specialization)")
public class MasterDataController {

    private final MasterDataService masterDataService;

    @GetMapping("/majors")
    @Operation(summary = "Lấy danh sách tất cả chuyên ngành")
    public ResponseEntity<ApiResponse<List<Major>>> getAllMajors() {
        List<Major> majors = masterDataService.getAllMajors();
        return ResponseEntity.ok(ApiResponse.success(majors));
    }

    @GetMapping("/campuses")
    @Operation(summary = "Lấy danh sách tất cả cơ sở")
    public ResponseEntity<ApiResponse<List<Campus>>> getAllCampuses() {
        List<Campus> campuses = masterDataService.getAllCampuses();
        return ResponseEntity.ok(ApiResponse.success(campuses));
    }

    @GetMapping("/courses")
    @Operation(summary = "Lấy danh sách tất cả khóa học")
    public ResponseEntity<ApiResponse<List<Course>>> getAllCourses() {
        List<Course> courses = masterDataService.getAllCourses();
        return ResponseEntity.ok(ApiResponse.success(courses));
    }

    @GetMapping("/specializations")
    @Operation(summary = "Lấy tất cả chuyên môn (có thể lọc theo majorId)")
    public ResponseEntity<ApiResponse<List<SpecializationResponse>>> getAllSpecializations(
            @RequestParam(required = false) Integer majorId) {

        List<SpecializationResponse> specializations = masterDataService.getAllSpecializations(majorId);
        return ResponseEntity.ok(ApiResponse.success(specializations));
    }

    @GetMapping("/majors/{id}/specializations")
    @Operation(summary = "Lấy danh sách chuyên môn theo chuyên ngành")
    public ResponseEntity<ApiResponse<List<SpecializationResponse>>> getSpecializationsByMajor(
            @PathVariable Integer id) {

        List<SpecializationResponse> specializations = masterDataService.getSpecializationsByMajorId(id);
        return ResponseEntity.ok(ApiResponse.success(specializations));
    }


    public record SpecializationResponse(
            Integer id,
            String name,
            String slug,
            Integer majorId,
            String majorName
    ) {
        public static SpecializationResponse from(Specialization specialization) {
            return new SpecializationResponse(
                    specialization.getId(),
                    specialization.getName(),
                    specialization.getSlug(),
                    specialization.getMajor().getId(),
                    specialization.getMajor().getName()
            );
        }
    }
}