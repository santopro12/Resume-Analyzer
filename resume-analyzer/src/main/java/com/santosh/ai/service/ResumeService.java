package com.santosh.ai.service;

import java.io.IOException;
import java.util.List;

import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import com.santosh.ai.dto.ResumeAnalysisResponse;
import com.santosh.ai.entity.Resume;
import com.santosh.ai.repository.ResumeRepository;

@Service
public class ResumeService {

    private final ResumeRepository repository;
    private final SkillExtractorService skillExtractorService;
    private final EducationExtractorService educationExtractorService;
    private final ExperienceExtractorService experienceExtractorService;
    private final ResumeScoreService resumeScoreService;
    private final GeminiService geminiService;

    public ResumeService(
            ResumeRepository repository,
            SkillExtractorService skillExtractorService,
            EducationExtractorService educationExtractorService,
            ExperienceExtractorService experienceExtractorService,
            ResumeScoreService resumeScoreService,
            GeminiService geminiService) {

        this.repository = repository;
        this.skillExtractorService = skillExtractorService;
        this.educationExtractorService = educationExtractorService;
        this.experienceExtractorService = experienceExtractorService;
        this.resumeScoreService = resumeScoreService;
        this.geminiService = geminiService;
    }
    
    public Resume getResumeById(Long id) {

        return repository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Resume Not Found"));
    }
    
    public List<Resume> getAllResumes() {

        return repository.findAll();
    }

    public ResumeAnalysisResponse uploadResume(
            MultipartFile file)
            throws IOException {

        PDDocument document =
                Loader.loadPDF(
                        file.getBytes());

        PDFTextStripper stripper =
                new PDFTextStripper();

        String text =
                stripper.getText(document);

        document.close();

        List<String> skills =
                skillExtractorService.extractSkills(text);

        System.out.println("Skills Found: " + skills);

        List<String> education =
                educationExtractorService.extractEducation(text);
        System.out.println("education Found: " + education);
        
        String experience =
                experienceExtractorService.extractExperience(text);
        int score =
                resumeScoreService.calculateScore(
                        skills,
                        education,
                        experience);
        String aiResponse;

        try {

            aiResponse =
                    geminiService.analyzeResume(text);

        } catch (Exception e) {

            aiResponse =
                    "AI Analysis unavailable. Gemini quota exceeded.";

            System.out.println(e.getMessage());
        }

        System.out.println(aiResponse);
        
        Resume resume = new Resume();

        resume.setFileName(
                file.getOriginalFilename());

        resume.setExtractedText(text);

        resume.setSkills(skills.toString());
        

        resume.setEducation(education.toString());

        resume.setExperience(experience);
        
        resume.setAiAnalysis(aiResponse);
        

        resume.setScore(score);
        resume= repository.save(resume);
        
        
        
        return new ResumeAnalysisResponse(
                resume.getId(),
                skills,
                education,
                experience,
                score,
                aiResponse
        );
    }
}
