package com.santosh.ai.service;

import org.springframework.stereotype.Service;

import com.santosh.ai.entity.Resume;
import com.santosh.ai.repository.ResumeRepository;

@Service
public class PremiumResumeService {

    private final ResumeRepository repository;
    private final GeminiService geminiService;

    public PremiumResumeService(
            ResumeRepository repository,
            GeminiService geminiService) {

        this.repository = repository;
        this.geminiService = geminiService;
    }

    public String generatePremiumResume(
            Long resumeId) {

        Resume resume =
                repository.findById(resumeId)
                        .orElseThrow();
        
        if (!Boolean.TRUE.equals(resume.getPaymentDone())) {
            throw new RuntimeException("Payment required");
        }

        String improvedResume =
                geminiService.generateImprovedResume(
                        resume.getExtractedText());

        resume.setPremium(true);
        resume.setImprovedResume(improvedResume);

        repository.save(resume);

        return improvedResume;
    }
}