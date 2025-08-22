package com.example.jobportal.service;

import lombok.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

@Service
public class StorageService {

    //@Value("${app.upload-dir:uploads/cv}")
    private String uploadDir;

    public String storeCv(Long userId, MultipartFile file) {
        try {
            File dir = new File(uploadDir + "/" + userId);
            if (!dir.exists()) dir.mkdirs();

            Path dest = new File(dir, System.currentTimeMillis() + "_" + file.getOriginalFilename()).toPath();
            Files.copy(file.getInputStream(), dest, StandardCopyOption.REPLACE_EXISTING);
            return dest.toString();
        } catch (Exception e) {
            throw new RuntimeException("Could not store file", e);
        }
    }
}
