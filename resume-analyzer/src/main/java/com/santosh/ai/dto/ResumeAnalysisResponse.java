package com.santosh.ai.dto;

import java.util.List;

public record ResumeAnalysisResponse(
		Long resumeId,
        List<String> skills,

        List<String> education,

        String experience,

        int score,
        String aiAnalysis

) {
}