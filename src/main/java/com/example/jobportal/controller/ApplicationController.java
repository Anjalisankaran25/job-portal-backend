package com.example.jobportal.controller;

import com.example.jobportal.entity.Application;
import com.example.jobportal.entity.Job;
import com.example.jobportal.entity.User;
import com.example.jobportal.repository.ApplicationRepository;
import com.example.jobportal.repository.JobRepository;
import com.example.jobportal.repository.UserRepository;
import com.example.jobportal.security.UserPrincipal;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/applications")
public class ApplicationController {
    @Autowired
    private ApplicationRepository applicationRepository;

    @Autowired
    private JobRepository jobRepository;

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/{jobId}")
    public Application applyForJob(@PathVariable Long jobId, @AuthenticationPrincipal UserPrincipal currentUser) {
        Job job = jobRepository.findById(jobId).orElseThrow();
        User candidate = userRepository.findById(currentUser.getId()).orElseThrow();

        Application application = new Application();
        application.setJob(job);
        application.setCandidate(candidate);

        return applicationRepository.save(application);
    }
}
