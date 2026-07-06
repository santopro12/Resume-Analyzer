package com.santosh.ai.controller;

import org.springframework.web.bind.annotation.*;

import com.santosh.ai.entity.Resume;
import com.santosh.ai.repository.ResumeRepository;
import com.santosh.ai.service.PdfService;
import com.santosh.ai.service.PremiumResumeService;

import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

@RestController
@RequestMapping("/api/premium")
public class PremiumController {

    private final PremiumResumeService service;
    private final ResumeRepository repository;
    private final PdfService pdfService;

    public PremiumController(
            PremiumResumeService service,
            ResumeRepository repository,
            PdfService pdfService) {

        this.service = service;
        this.repository = repository;
        this.pdfService = pdfService;
    }
    
    @GetMapping("/download/{id}")
    public ResponseEntity<byte[]> download(
            @PathVariable Long id)
            throws Exception {

        Resume resume =
                repository.findById(id)
                        .orElseThrow();

        byte[] pdf =
                pdfService.generatePdf(
                        resume.getImprovedResume());

        return ResponseEntity.ok()
                .header(
                        HttpHeaders.CONTENT_DISPOSITION,
                        "attachment; filename=ImprovedResume.pdf")
                .contentType(
                        MediaType.APPLICATION_PDF)
                .body(pdf);
    }
    
    

    @PostMapping("/{id}")
    public String upgradeResume(
            @PathVariable Long id) {

        return service.generatePremiumResume(id);
    }
}