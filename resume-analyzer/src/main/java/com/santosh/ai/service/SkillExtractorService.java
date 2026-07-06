package com.santosh.ai.service;

import java.util.ArrayList;
import java.util.List;


import org.springframework.stereotype.Service;

@Service
public class SkillExtractorService {

    public List<String> extractSkills(String text) {

        List<String> skills = new ArrayList<>();

        String[] lines = text.split("\\r?\\n");

        boolean skillSection = false;

        for (String line : lines) {

            line = line.trim();

            if (line.equalsIgnoreCase("SKILLS")) {
                skillSection = true;
                continue;
            }

            if (skillSection) {

                if (line.equalsIgnoreCase("PROJECTS")
                        || line.equalsIgnoreCase("EDUCATION")
                        || line.equalsIgnoreCase("EXPERIENCE")) {
                    break;
                }

                if (!line.isBlank()) {
                    skills.add(line);
                }
            }
        }

        return skills;
    }
}