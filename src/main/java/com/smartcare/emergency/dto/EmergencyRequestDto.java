package com.smartcare.emergency.dto;

import lombok.Data;

@Data
public class EmergencyRequestDto {
    private Integer patientId;
    private String fullName;
    private String phone;
    private String emergencyType;
    private LocationDetails location;
}


