package com.smartcare.emergency.controller;

import com.smartcare.emergency.dto.EmergencyRequestDto;
import com.smartcare.emergency.dto.EmergencyResponseDto;
import com.smartcare.emergency.service.implementation.EmergencyRequestProcessorImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/emergency")
public class EmergencyController {

    private final EmergencyRequestProcessorImpl emergencyRequestProcessor;

    @Autowired
    public EmergencyController(EmergencyRequestProcessorImpl emergencyRequestProcessor) {
        this.emergencyRequestProcessor = emergencyRequestProcessor;
    }

    @PostMapping("new")
    public ResponseEntity<?> requestEmergency(
            @RequestBody EmergencyRequestDto requestDto
            ){
        EmergencyResponseDto response =
                emergencyRequestProcessor.requestEmergency(requestDto);

        return ResponseEntity.status(200)
                .body(response);
    }
}
