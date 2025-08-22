package com.example.jobportal.service;

import com.example.jobportal.entity.CandidateProfile;
import com.example.jobportal.entity.RecruiterProfile;
import com.example.jobportal.entity.User;
import com.example.jobportal.repository.CandidateProfileRepository;
import com.example.jobportal.repository.RecruiterProfileRepository;
import com.example.jobportal.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class ProfileService {

    private final CandidateProfileRepository candidateRepo;
    private final RecruiterProfileRepository recruiterRepo;
    private final UserRepository userRepository;
    private final StorageService storageService;

    public ProfileService(CandidateProfileRepository candidateRepo, RecruiterProfileRepository recruiterRepo,
                          UserRepository userRepository, StorageService storageService) {
        this.candidateRepo = candidateRepo;
        this.recruiterRepo = recruiterRepo;
        this.userRepository = userRepository;
        this.storageService = storageService;
    }

    public CandidateProfile getOrCreateCandidateProfile(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return candidateRepo.findByCandidate(user).orElseGet(() -> {
            CandidateProfile p = new CandidateProfile();
            p.setCandidate(user);
            return candidateRepo.save(p);
        });
    }

    public RecruiterProfile getOrCreateRecruiterProfile(String username) {
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return recruiterRepo.findByRecruiter(user).orElseGet(() -> {
            RecruiterProfile p = new RecruiterProfile();
            p.setRecruiter(user);
            return recruiterRepo.save(p);
        });
    }

    public CandidateProfile updateCandidateProfile(String username, CandidateProfile dto) {
        CandidateProfile p = getOrCreateCandidateProfile(username);
        p.setFullName(dto.getFullName());
        p.setSkills(dto.getSkills());
        p.setExperience(dto.getExperience());
        return candidateRepo.save(p);
    }

    public RecruiterProfile updateRecruiterProfile(String username, RecruiterProfile dto) {
        RecruiterProfile p = getOrCreateRecruiterProfile(username);
        p.setCompanyName(dto.getCompanyName());
        p.setCompanyWebsite(dto.getCompanyWebsite());
        p.setContactNumber(dto.getContactNumber());
        return recruiterRepo.save(p);
    }

    public CandidateProfile uploadCandidateCv(String username, MultipartFile cv) {
        CandidateProfile p = getOrCreateCandidateProfile(username);
        String path = storageService.storeCv(p.getCandidate().getId(), cv);
        p.setCvFilePath(path);
        return candidateRepo.save(p);
    }
}
