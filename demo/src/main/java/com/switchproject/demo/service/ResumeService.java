package com.switchproject.demo.service;

import com.switchproject.demo.dto.ResumeRequest;
import com.switchproject.demo.dto.ResumeResponse;
import com.switchproject.demo.model.Resume;
import com.switchproject.demo.model.User;
import com.switchproject.demo.repository.ResumeRepository;
import com.switchproject.demo.repository.UserRepository;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

@Service
public class ResumeService {

    private final ResumeRepository resumeRepository;
    private final UserRepository userRepository;

    public ResumeService(
            ResumeRepository resumeRepository,
            UserRepository userRepository) {

        this.resumeRepository = resumeRepository;
        this.userRepository = userRepository;
    }

    public ResumeResponse createResume(ResumeRequest request) {

        String email = SecurityContextHolder
                .getContext()
                .getAuthentication()
                .getName();

        User user = userRepository.findByEmail(email)
                .orElseThrow(() ->
                        new RuntimeException("User not found"));

        Resume resume = new Resume();

        resume.setTitle(request.getTitle());
        resume.setUser(user);

        Resume savedResume = resumeRepository.save(resume);

        return new ResumeResponse(
                savedResume.getId(),
                savedResume.getTitle()
        );
    }
}