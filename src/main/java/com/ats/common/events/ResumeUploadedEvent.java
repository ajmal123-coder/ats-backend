package com.ats.common.events;

public record ResumeUploadedEvent(Long resumeId, String content, String fileName){
}
