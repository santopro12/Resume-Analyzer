package com.santosh.ai.controller;

import com.santosh.ai.service.GeminiService;
import java.io.IOException;
import java.util.List;

import com.santosh.ai.dto.ResumeAnalysisResponse;
import com.santosh.ai.entity.Resume;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.santosh.ai.service.ResumeService;

@RestController
@RequestMapping("/api/resume")
public class ResumeController {

    private final GeminiService geminiService;
	private final ResumeService service;

    public ResumeController(
            ResumeService service, GeminiService geminiService) {

        this.service = service;
		this.geminiService = geminiService;
    }

    @PostMapping("/upload")
    public ResumeAnalysisResponse upload(
            @RequestParam("file") MultipartFile file)
            throws IOException {

        return service.uploadResume(file);
    }
    @GetMapping("/all")
    public List<Resume> getAllResumes() {

        return service.getAllResumes();
    }
    @GetMapping("/test-gemini")
    public String testGemini() {

        System.out.println("Gemini API Called");

        return "Working";
    }
    
    
    @GetMapping("/download/{id}")
    public String downloadResume(
            @PathVariable Long id) {

        Resume resume =
                service.getResumeById(id);

        return resume.getImprovedResume();
    }
}