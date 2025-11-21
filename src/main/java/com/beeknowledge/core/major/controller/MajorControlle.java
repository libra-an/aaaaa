package com.beeknowledge.core.major.controller;

import com.beeknowledge.core.major.service.MajorService;
import com.beeknowledge.model.dto.response.MajorResponse;
import com.beeknowledge.util.ResponseObject;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/majors")
@RequiredArgsConstructor
public class MajorControlle {
    private final MajorService majorService;

    // API load Majors cho combobox
    @GetMapping("/all")
    public ResponseObject<List<MajorResponse>> getAllMajors() {
        List<MajorResponse> majors = majorService.findAll();
        return new ResponseObject<>(majors);
    }
}
