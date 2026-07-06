package com.santosh.ai.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.*;

import com.santosh.ai.entity.Resume;
import com.santosh.ai.repository.ResumeRepository;
import com.santosh.ai.service.PaymentService;

@RestController
@RequestMapping("/api/payment")
public class PaymentController {

    private final ResumeRepository repository;
    private final PaymentService paymentService;

    public PaymentController(
            ResumeRepository repository,
            PaymentService paymentService) {

        this.repository = repository;
        this.paymentService = paymentService;
    }
    
    @PostMapping("/create-order/{resumeId}")
    public Map<String, Object> createOrder(
            @PathVariable Long resumeId)
            throws Exception {
    	
    		System.out.println("Create Order API Called");

    	
        return paymentService.createOrder(
                resumeId);
    }

    @PostMapping("/verify")
    public String verifyPayment(
            @RequestParam Long resumeId,
            @RequestParam String paymentId) {

        Resume resume =
                repository.findById(resumeId)
                        .orElseThrow();

        resume.setPaymentDone(true);
        resume.setPaymentId(paymentId);

        repository.save(resume);

        return "Payment Success";
    }
    
    @GetMapping("/status/{resumeId}")
    public boolean paymentStatus(
            @PathVariable Long resumeId) {

        Resume resume =
                repository.findById(resumeId)
                        .orElseThrow();

        return Boolean.TRUE.equals(
                resume.getPaymentDone());
    }
}