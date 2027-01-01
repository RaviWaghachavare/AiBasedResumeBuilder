package com.switchproject.demo.controller;

import com.switchproject.demo.dto.CreateResumeRequest;
import com.switchproject.demo.dto.ResumeResponse;
import com.switchproject.demo.dto.UpdateResumeRequest;
import com.switchproject.demo.model.Resume;
import com.switchproject.demo.service.ResumeService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/resumes")
public class ResumeController {

    private final ResumeService resumeService;

    public ResumeController(ResumeService resumeService) {
        this.resumeService = resumeService;
    }

    @GetMapping
    public ResponseEntity<List<ResumeResponse>> getMyResumes(
            Authentication authentication) {

        return ResponseEntity.ok(
                resumeService.getMyResumes(authentication)
        );
    }
    @GetMapping("/{id}")
    public ResponseEntity<ResumeResponse> getResumeById(
            @PathVariable Long id,
            Authentication authentication) {

        return ResponseEntity.ok(
                resumeService.getResumeById(id, authentication)
        );
    }
    @PostMapping
    public ResponseEntity<Resume> createResume(
            @Valid @RequestBody CreateResumeRequest request,
            Authentication authentication) {

        return ResponseEntity.ok(
                resumeService.createResume(request, authentication)
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<ResumeResponse> updateResume(
            @PathVariable Long id,
            @Valid @RequestBody UpdateResumeRequest request,
            Authentication authentication) {

        return ResponseEntity.ok(
                resumeService.updateResume(id, request, authentication)
        );
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteResume(
            @PathVariable Long id,
            Authentication authentication) {

        resumeService.deleteResume(id, authentication);
        return ResponseEntity.noContent().build();
    }
}