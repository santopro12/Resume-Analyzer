package com.santosh.ai.service;

import java.util.HashMap;
import java.util.Map;

import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.razorpay.Order;
import com.razorpay.RazorpayClient;

@Service
public class PaymentService {

    @Value("${razorpay.key.id}")
    private String keyId;

    @Value("${razorpay.key.secret}")
    private String keySecret;

    public Map<String, Object> createOrder(
            Long resumeId) throws Exception {
    		System.out.println("Payment Service Called");

        RazorpayClient razorpay =
                new RazorpayClient(
                        keyId,
                        keySecret);
        System.out.println("Razorpay Client Created");

        JSONObject options =
                new JSONObject();

        options.put("amount", 49900);
        options.put("currency", "INR");
        options.put(
                "receipt",
                "resume_" + resumeId);

        Order razorpayOrder =
                razorpay.orders.create(options);
        System.out.println("Order Created Successfully");
        System.out.println(razorpayOrder);

        Map<String, Object> response =
                new HashMap<>();

        response.put("resumeId", resumeId);
        response.put("orderId",
                razorpayOrder.get("id"));
        response.put("amount",
                razorpayOrder.get("amount"));
        response.put("currency",
                razorpayOrder.get("currency"));
        

        return response;
    }
}