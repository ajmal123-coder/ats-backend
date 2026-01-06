package com.ats.resumes.internal;

import com.ats.common.events.ResumeUploadedEvent;
import com.ats.resumes.api.ResumeService;
import lombok.RequiredArgsConstructor;
import org.apache.tika.Tika;
import org.apache.tika.exception.TikaException;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

@Service
@RequiredArgsConstructor
public class ResumeServiceImpl implements ResumeService{

    private final ApplicationEventPublisher eventPublisher;
    private final Tika tika = new Tika();

    @Override
    public Long uploadResume(MultipartFile file){

        validateFile(file);

        String content = extractText(file);

        Long resumeId = System.currentTimeMillis();

        eventPublisher.publishEvent(
                new ResumeUploadedEvent(resumeId, content, file.getOriginalFilename())
        );

        return resumeId;
    }

    private void validateFile(MultipartFile file){
        if (file.isEmpty()){
            throw new IllegalArgumentException("file is Empty");
        }
        if (!file.getOriginalFilename().endsWith(".pdf")){
            throw new IllegalArgumentException("Only Pdf file supported");
        }
    }

    private String extractText(MultipartFile file){
        try{
            return tika.parseToString(file.getInputStream());
        } catch (IOException | TikaException c){
            throw new RuntimeException("Failed to parse resume as PDF");
        }
    }
}
