package com.beeknowledge.core.client.service.common;

import com.beeknowledge.entity.Campus;
import com.beeknowledge.entity.Course;
import com.beeknowledge.entity.Major;
import com.beeknowledge.entity.Specialization;
import com.beeknowledge.repository.CampusRepository;
import com.beeknowledge.repository.CourseRepository;
import com.beeknowledge.repository.MajorRepository;
import com.beeknowledge.repository.SpecializationRepository;
import com.beeknowledge.core.client.controller.common.MasterDataController.SpecializationResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional(readOnly = true)
public class MasterDataService {
    private final MajorRepository majorRepository;
    private final CampusRepository campusRepository;
    private final CourseRepository courseRepository;
    private final SpecializationRepository specializationRepository;
    /**
     * Lấy tất cả chuyên ngành
     */
    public List<Major> getAllMajors() {
        log.info("Fetching all majors");
        return majorRepository.findAll();
    }
    public List<Campus> getAllCampuses() {
        log.info("Fetching all campuses");
        return campusRepository.findAll();
    }
    /**
     * Lấy tất cả khóa học
     */
    public List<Course> getAllCourses() {
        log.info("Fetching all courses");
        return courseRepository.findAll();
    }
    /**
     * Lấy tất cả chuyên môn (có thể lọc theo majorId)
     */
    public List<SpecializationResponse> getAllSpecializations(Integer majorId) {
        log.info("Fetching all specializations, majorId filter: {}", majorId);

        List<Specialization> specializations;

        if (majorId != null) {
            specializations = specializationRepository.findByMajorId(majorId);
        } else {
            specializations = specializationRepository.findAllWithMajor();
        }

        return specializations.stream()
                .map(SpecializationResponse::from)
                .collect(Collectors.toList());
    }
    /**
     * Lấy danh sách chuyên môn theo majorId
     */
    public List<SpecializationResponse> getSpecializationsByMajorId(Integer majorId) {
        log.info("Fetching specializations for majorId: {}", majorId);

        List<Specialization> specializations = specializationRepository.findByMajorId(majorId);

        return specializations.stream()
                .map(SpecializationResponse::from)
                .collect(Collectors.toList());
    }
}