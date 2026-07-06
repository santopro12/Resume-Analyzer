package com.santosh.ai.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "resumes")
public class Resume {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fileName;

    @Column(length = 20000)
    private String extractedText;
    
    @Column(columnDefinition = "TEXT")
    private String skills;

    @Column(columnDefinition = "TEXT")
    private String education;

    @Column(columnDefinition = "TEXT")
    private String experience;
    
    @Column(columnDefinition = "LONGTEXT")
    private String aiAnalysis;

    public String getAiAnalysis() {
		return aiAnalysis;
	}

	public void setAiAnalysis(String aiAnalysis) {
		this.aiAnalysis = aiAnalysis;
	}
	
	
	@Column(nullable = false)
	private Boolean premium = false;
	
	@Column(columnDefinition = "LONGTEXT")
	private String improvedResume;

	public String getImprovedResume() {
		return improvedResume;
	}

	public void setImprovedResume(String improvedResume) {
		this.improvedResume = improvedResume;
	}

	public Boolean getPremium() {
		return premium;
	}

	public void setPremium(Boolean premium) {
		this.premium = premium;
	}


	

	public String getSkills() {
		return skills;
	}

	public void setSkills(String skills) {
		this.skills = skills;
	}

	public String getEducation() {
		return education;
	}

	public void setEducation(String education) {
		this.education = education;
	}

	public String getExperience() {
		return experience;
	}

	public void setExperience(String experience) {
		this.experience = experience;
	}

	public Integer getScore() {
		return score;
	}

	public void setScore(Integer score) {
		this.score = score;
	}

	private Integer score;

    public Resume() {}

    public Long getId() {
        return id;
    }

    public String getFileName() {
        return fileName;
    }

    public String getExtractedText() {
        return extractedText;
    }

    public void setFileName(String fileName) {
        this.fileName = fileName;
    }

    public void setExtractedText(String extractedText) {
        this.extractedText = extractedText;
    }
    @Column(nullable = false)
    private Boolean paymentDone = false;

    private String paymentId;

    private Double amount;

	public Boolean getPaymentDone() {
		return paymentDone;
	}

	public void setPaymentDone(Boolean paymentDone) {
		this.paymentDone = paymentDone;
	}

	public String getPaymentId() {
		return paymentId;
	}

	public void setPaymentId(String paymentId) {
		this.paymentId = paymentId;
	}

	public Double getAmount() {
		return amount;
	}

	public void setAmount(Double amount) {
		this.amount = amount;
	}
}