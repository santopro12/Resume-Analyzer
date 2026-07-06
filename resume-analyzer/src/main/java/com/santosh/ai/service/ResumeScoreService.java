package com.santosh.ai.service;

import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class ResumeScoreService {

    public int calculateScore(
            List<String> skills,
            List<String> education,
            String experience) {

        int score = 0;

        score += skills.size() * 5;

        score += education.size() * 10;

        if ("Experienced".equals(experience)) {
            score += 20;
        }

        return Math.min(score, 100);
    }
}
