package com.santosh.ai.dto;

public record DashboardResponse(
        long totalResumes,
        long premiumResumes,
        double averageScore
) {
}
