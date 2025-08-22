package com.example.jobportal.controller;

import com.example.jobportal.entity.Application;
import com.example.jobportal.entity.CandidateProfile;
import com.example.jobportal.entity.Job;
import com.example.jobportal.service.ApplicationService;
import com.example.jobportal.service.JobService;
import com.example.jobportal.service.ProfileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
@RequestMapping("/api/candidate")
@PreAuthorize("hasRole('CANDIDATE')")
public class CandidateController {

    private final JobService jobService;
    private final ApplicationService applicationService;
    private final ProfileService profileService;

    public CandidateController(JobService jobService, ApplicationService applicationService, ProfileService profileService) {
        this.jobService = jobService;
        this.applicationService = applicationService;
        this.profileService = profileService;
    }

    @GetMapping("/jobs")
    public ResponseEntity<List<Job>> viewJobs() {
        return ResponseEntity.ok(jobService.getAllJobs());
    }

    @PostMapping("/apply/{jobId}")
    public ResponseEntity<Application> applyJob(@PathVariable Long jobId,
                                                @RequestParam("cv") MultipartFile cv,
                                                Authentication auth) {
        return ResponseEntity.ok(applicationService.applyJob(jobId, auth.getName(), cv));
    }

    @GetMapping("/applied-jobs")
    public ResponseEntity<List<Application>> myApplications(Authentication auth) {
        return ResponseEntity.ok(applicationService.getApplicationsByCandidate(auth.getName()));
    }

    @GetMapping("/profile")
    public ResponseEntity<CandidateProfile> getProfile(Authentication auth) {
        return ResponseEntity.ok(profileService.getOrCreateCandidateProfile(auth.getName()));
    }

    @PutMapping("/profile")
    public ResponseEntity<CandidateProfile> updateProfile(@RequestBody CandidateProfile dto, Authentication auth) {
        return ResponseEntity.ok(profileService.updateCandidateProfile(auth.getName(), dto));
    }

    @PostMapping("/upload-cv")
    public ResponseEntity<CandidateProfile> uploadCv(@RequestParam("cv") MultipartFile cv, Authentication auth) {
        return ResponseEntity.ok(profileService.uploadCandidateCv(auth.getName(), cv));
    }
}
