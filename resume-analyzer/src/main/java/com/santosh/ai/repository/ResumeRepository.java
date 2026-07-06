package com.santosh.ai.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.santosh.ai.entity.Resume;

public interface ResumeRepository
        extends JpaRepository<Resume, Long> {
}
