package com.santosh.ai.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.web.bind.annotation.*;

import com.santosh.ai.entity.Resume;
import com.santosh.ai.repository.ResumeRepository;

@RestController
@RequestMapping("/api/dashboard")
public class DashboardController {

    private final ResumeRepository repository;

    public DashboardController(
            ResumeRepository repository) {

        this.repository = repository;
    }
    

    @GetMapping("/stats")
    public Map<String, Object> stats() {

        List<Resume> resumes =
                repository.findAll();

        int totalResumes =
                resumes.size();
        long premiumResumes =
                resumes.stream()
                       .filter(r -> Boolean.TRUE.equals(r.getPremium()))
                       .count();
        

        double averageScore =
                resumes.stream()
                        .filter(r -> r.getScore() != null)
                        .mapToInt(Resume::getScore)
                        .average()
                        .orElse(0);

        int highestScore =
                resumes.stream()
                        .filter(r -> r.getScore() != null)
                        .mapToInt(Resume::getScore)
                        .max()
                        .orElse(0);

        Map<String, Object> result =
                new HashMap<>();

        result.put("totalResumes", totalResumes);
        result.put("premiumResumes", premiumResumes);
        result.put("averageScore", averageScore);
        result.put("highestScore", highestScore);

        return result;
    }
}