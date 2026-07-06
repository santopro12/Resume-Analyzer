package com.santosh.ai.service;

import org.springframework.stereotype.Service;

import com.santosh.ai.dto.DashboardResponse;
import com.santosh.ai.entity.Resume;
import com.santosh.ai.repository.ResumeRepository;

@Service
public class DashboardService {

    private final ResumeRepository repository;

    public DashboardService(ResumeRepository repository) {
        this.repository = repository;
    }

    public DashboardResponse getStats() {

        long totalResumes =
                repository.count();

        long premiumResumes =
                repository.findAll()
                          .stream()
                          .filter(r -> Boolean.TRUE.equals(r.getPremium()))
                          .count();

        double avgScore =
                repository.findAll()
                          .stream()
                          .filter(r -> r.getScore() != null)
                          .mapToInt(Resume::getScore)
                          .average()
                          .orElse(0);

        return new DashboardResponse(
                totalResumes,
                premiumResumes,
                avgScore);
    }
}
