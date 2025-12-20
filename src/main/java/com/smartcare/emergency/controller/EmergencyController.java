package com.smartcare.emergency.controller;

import com.smartcare.emergency.service.implementation.EmergencyServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/emergency")
public class EmergencyController {

    private final EmergencyServiceImpl emergencyService;

    @Autowired
    public EmergencyController(EmergencyServiceImpl emergencyService) {
        this.emergencyService = emergencyService;
    }

    @PostMapping("new")
    public ResponseEntity<?> requestEmergency(){
        
    }
}
