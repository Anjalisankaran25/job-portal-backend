package com.example.jobportal.service;

import com.example.jobportal.entity.Application;
import com.example.jobportal.entity.Job;
import com.example.jobportal.entity.User;
import com.example.jobportal.repository.ApplicationRepository;
import com.example.jobportal.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@Service
public class ApplicationService {

    private final ApplicationRepository applicationRepository;
    private final UserRepository userRepository;
    private final JobService jobService;
    private final StorageService storageService;

    public ApplicationService(ApplicationRepository applicationRepository, UserRepository userRepository,
                              JobService jobService, StorageService storageService) {
        this.applicationRepository = applicationRepository;
        this.userRepository = userRepository;
        this.jobService = jobService;
        this.storageService = storageService;
    }

    public Application applyJob(Long jobId, String candidateUsername, MultipartFile cv) {
        User candidate = userRepository.findByUsername(candidateUsername)
                .orElseThrow(() -> new RuntimeException("Candidate not found"));

        Job job = jobService.getById(jobId);

        String cvPath = storageService.storeCv(candidate.getId(), cv);

        Application app = new Application();
        app.setJob(job);
        app.setCandidate(candidate);
        app.setCvFilePath(cvPath);

        return applicationRepository.save(app);
    }

    public List<Application> getApplicationsByJob(Long jobId) {
        Job job = jobService.getById(jobId);
        return applicationRepository.findByJob(job);
    }

    public List<Application> getApplicationsByCandidate(String candidateUsername) {
        User candidate = userRepository.findByUsername(candidateUsername)
                .orElseThrow(() -> new RuntimeException("Candidate not found"));
        return applicationRepository.findByCandidate(candidate);
    }
}
