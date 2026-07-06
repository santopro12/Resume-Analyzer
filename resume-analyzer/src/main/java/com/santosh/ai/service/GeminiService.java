package com.santosh.ai.service;

import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class GeminiService {

    @Value("${gemini.api.key}")
    private String apiKey;

    private final RestTemplate restTemplate =
            new RestTemplate();

    public String analyzeResume(String resumeText) {

        String url =
                "https://generativelanguage.googleapis.com/v1beta/models/gemini-2.0-flash:generateContent?key="
                        + apiKey;

        String prompt = """
                Analyze this resume and provide:

                1. Skills
                2. Education
                3. Experience Level
                4. Resume Score out of 100
                5. Suggestions for improvement

                Resume:
                """
                + resumeText;

        Map<String, Object> requestBody =
                Map.of(
                        "contents",
                        new Object[] {
                                Map.of(
                                        "parts",
                                        new Object[] {
                                                Map.of(
                                                        "text",
                                                        prompt)
                                        })
                        });

        HttpHeaders headers =
                new HttpHeaders();

        headers.setContentType(
                MediaType.APPLICATION_JSON);

        HttpEntity<Map<String, Object>> entity =
                new HttpEntity<>(
                        requestBody,
                        headers);

        ResponseEntity<String> response =
                restTemplate.postForEntity(
                        url,
                        entity,
                        String.class);

        return response.getBody();
    }
    public String generateImprovedResume(
            String resumeText) {

        try {

            String url =
                    "https://generativelanguage.googleapis.com/v1beta/models/gemini-2.0-flash:generateContent?key="
                            + apiKey;

            String prompt = """
                    Rewrite this resume professionally.

                    Improve:
                    - Professional Summary
                    - ATS Keywords
                    - Skills
                    - Projects
                    - Experience

                    Return the complete improved resume.

                    Resume:
                    """
                    + resumeText;

            Map<String, Object> requestBody =
                    Map.of(
                            "contents",
                            new Object[] {
                                    Map.of(
                                            "parts",
                                            new Object[] {
                                                    Map.of(
                                                            "text",
                                                            prompt)
                                            })
                            });

            HttpHeaders headers =
                    new HttpHeaders();

            headers.setContentType(
                    MediaType.APPLICATION_JSON);

            HttpEntity<Map<String, Object>> entity =
                    new HttpEntity<>(
                            requestBody,
                            headers);

            ResponseEntity<String> response =
                    restTemplate.postForEntity(
                            url,
                            entity,
                            String.class);

            return response.getBody();

        } catch (Exception e) {

            return """
                    PROFESSIONAL SUMMARY

                    Java Full Stack Developer with strong knowledge of
                    Spring Boot, MySQL, JavaScript and Python.

                    SKILLS
                    • Java
                    • Spring Boot
                    • MySQL
                    • HTML
                    • CSS
                    • JavaScript
                    • Python

                    PROJECTS
                    • AI Resume Analyzer
                    • Employee Management System

                    ACHIEVEMENTS
                    • Built scalable web applications.
                    • Improved ATS compatibility.
                    • Developed AI-powered resume analysis system.
                    """;
        }
    }
}