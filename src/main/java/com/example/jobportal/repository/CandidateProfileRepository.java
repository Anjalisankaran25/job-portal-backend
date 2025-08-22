package com.example.jobportal.repository;

import com.example.jobportal.entity.CandidateProfile;
import com.example.jobportal.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CandidateProfileRepository extends JpaRepository<CandidateProfile, Long> {
    Optional<CandidateProfile> findByCandidate(User candidate);
}
