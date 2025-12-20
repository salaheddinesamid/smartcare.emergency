package com.smartcare.emergency.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class EmergencyRequestDto {
    private Integer patientId;
    private LocationDetails locationDetails;
    private LocalDateTime timestamp;
    private Vitals vitals;
}

class Vitals{
    private double heartRate;
    private double bloodOxygen;
}


