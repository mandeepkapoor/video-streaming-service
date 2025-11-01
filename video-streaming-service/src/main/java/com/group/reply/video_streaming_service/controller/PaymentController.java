package com.group.reply.video_streaming_service.controller;

import com.group.reply.video_streaming_service.model.PaymentRequest;
import com.group.reply.video_streaming_service.service.PaymentService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
import java.util.Map;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    private final PaymentService service;

    public PaymentController(PaymentService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Map<String, String>> pay(@Valid @RequestBody PaymentRequest req) {
        service.process(req);
        // No persistence ID to return; just signal creation.
        return ResponseEntity.created(URI.create("/payments")).body(Map.of("status", "accepted"));
    }
}
