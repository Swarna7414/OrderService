package com.microservice.Order.Service.Controller;

import com.microservice.Order.Service.DTO.SupportRequest;
import com.microservice.Order.Service.DTO.SupportResponse;
import com.microservice.Order.Service.Service.AIService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/support")
public class AIController {

    private final AIService aiService;

    public AIController(AIService aiService) {
        this.aiService = aiService;
    }

    @PostMapping("/hit")
    public ResponseEntity<SupportResponse> handleSupportResponse(@Valid @RequestBody SupportRequest supportRequest){
        SupportResponse response = aiService.getResponseFromAI(supportRequest);
        return ResponseEntity.ok(response);
    }
}