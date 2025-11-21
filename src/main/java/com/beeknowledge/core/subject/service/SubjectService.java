package com.beeknowledge.core.subject.service;

import com.beeknowledge.entity.Subject;
import com.beeknowledge.model.dto.response.SubjectResponse;
import com.beeknowledge.repository.SubjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class SubjectService {
    @Autowired
    private SubjectRepository subjectRepository;
    public List<SubjectResponse> getSubjectsByMajor(Integer majorId) {
        if (majorId == null) {
            return Collections.emptyList();
        }

        List<Subject> subjects = subjectRepository.findByMajorId(majorId);

        // Ánh xạ (mapping) từ Subject Entity sang SubjectResponse DTO
        return subjects.stream()
                .map(s -> SubjectResponse.builder()
                        .id(s.getId())
                        .name(s.getName())
                        .code(s.getCode())
                        .build())
                .collect(Collectors.toList());
    }
}
