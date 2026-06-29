package com.example.teacherarchive.service;

public interface AiService {
    
    String chat(String prompt);
    
    String chatWithContext(String prompt, String context);
    
    String generateTeacherSummary(String teacherInfo);
    
    String analyzeTeacherData(String data);
}
