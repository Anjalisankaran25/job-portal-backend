package com.example.jobportal.repository;

import com.example.jobportal.entity.RecruiterProfile;
import com.example.jobportal.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RecruiterProfileRepository extends JpaRepository<RecruiterProfile, Long> {
    Optional<RecruiterProfile> findByRecruiter(User recruiter);
}
