package com.santosh.ai.service;

import org.springframework.stereotype.Service;

@Service
public class ExperienceExtractorService {

    public String extractExperience(String text) {

        String lower = text.toLowerCase();

        if (lower.contains("internship")
                || lower.contains("intern")
                || lower.contains("experience")) {

            return "Experienced";
        }

        return "Fresher";
    }
}