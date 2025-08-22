package com.example.jobportal.controller;

import com.example.jobportal.entity.Application;
import com.example.jobportal.entity.Job;
import com.example.jobportal.entity.RecruiterProfile;
import com.example.jobportal.service.ApplicationService;
import com.example.jobportal.service.JobService;
import com.example.jobportal.service.ProfileService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/recruiter")
@PreAuthorize("hasRole('RECRUITER')")
public class RecruiterController {

    private final JobService jobService;
    private final ApplicationService applicationService;
    private final ProfileService profileService;

    public RecruiterController(JobService jobService, ApplicationService applicationService, ProfileService profileService) {
        this.jobService = jobService;
        this.applicationService = applicationService;
        this.profileService = profileService;
    }

    @PostMapping("/add-job")
    public ResponseEntity<Job> addJob(@RequestBody Job job, Authentication auth) {
        return ResponseEntity.ok(jobService.addJob(job, auth.getName()));
    }

    @GetMapping("/my-jobs")
    public ResponseEntity<List<Job>> myJobs(Authentication auth) {
        return ResponseEntity.ok(jobService.getJobsByRecruiter(auth.getName()));
    }

    @GetMapping("/applications/{jobId}")
    public ResponseEntity<List<Application>> getApplications(@PathVariable Long jobId) {
        return ResponseEntity.ok(applicationService.getApplicationsByJob(jobId));
    }

    @GetMapping("/profile")
    public ResponseEntity<RecruiterProfile> getProfile(Authentication auth) {
        System.out.println("Authentication: " + auth);
        return ResponseEntity.ok(profileService.getOrCreateRecruiterProfile(auth.getName()));
    }

    @PutMapping("/profile")
    public ResponseEntity<RecruiterProfile> updateProfile(@RequestBody RecruiterProfile dto, Authentication auth) {
        return ResponseEntity.ok(profileService.updateRecruiterProfile(auth.getName(), dto));
    }
}

