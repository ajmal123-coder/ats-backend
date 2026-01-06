package com.ats.resumes.api;

import org.springframework.web.multipart.MultipartFile;

public interface ResumeService {

    Long uploadResume(MultipartFile file);
}
