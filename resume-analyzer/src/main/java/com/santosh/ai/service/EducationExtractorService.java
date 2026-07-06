package com.santosh.ai.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class EducationExtractorService {

    public List<String> extractEducation(String text) {

        List<String> education = new ArrayList<>();

        String[] lines = text.split("\\r?\\n");

        boolean educationSection = false;

        for (String line : lines) {

            line = line.trim();

            if (line.equalsIgnoreCase("EDUCATION")) {
                educationSection = true;
                continue;
            }

            if (educationSection) {

                if (line.equalsIgnoreCase("SKILLS")
                        || line.equalsIgnoreCase("PROJECTS")
                        || line.equalsIgnoreCase("EXPERIENCE")) {
                    break;
                }

                if (!line.isBlank()) {
                    education.add(line);
                }
            }
        }

        return education;
    }
}