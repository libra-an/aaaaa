package com.beeknowledge.core.subject.controller;

import com.beeknowledge.core.major.service.MajorService;
import com.beeknowledge.core.subject.service.SubjectService;
import com.beeknowledge.model.dto.response.SubjectResponse;
import com.beeknowledge.util.ResponseObject;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/majors")
@RequiredArgsConstructor
public class SubjectController {
    @Autowired
    private SubjectService subjectService;
    @GetMapping("/{majorId}/subjects")
    public ResponseObject<List<SubjectResponse>> getSubjectsByMajor(@PathVariable Integer majorId) {
        List<SubjectResponse> subjects = subjectService.getSubjectsByMajor(majorId);
        return new ResponseObject<>(subjects);
    }
}
