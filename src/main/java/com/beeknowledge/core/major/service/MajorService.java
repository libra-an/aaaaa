package com.beeknowledge.core.major.service;

import com.beeknowledge.entity.Major;
import com.beeknowledge.model.dto.response.MajorResponse;
import com.beeknowledge.repository.MajorRepository;
import com.beeknowledge.util.ResponseObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class MajorService {
    @Autowired
    private MajorRepository majorRepository;

    public List<MajorResponse> findAll() {
        List<Major> majors = majorRepository.findAll();

        // Ánh xạ Major Entity sang MajorResponse DTO
        return majors.stream()
                .map(major -> MajorResponse.builder()
                        .id(major.getId())
                        .name(major.getName())
                        .build())
                .collect(Collectors.toList());
    }
}
