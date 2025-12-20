package com.smartcare.emergency.service;

import com.smartcare.emergency.dto.EmergencyRequestDto;
import com.smartcare.emergency.dto.EmergencyResponseDto;

public interface EmergencyService {

    /**
     * This function handles emergency new requests
     * @param requestDto
     * @return details about new emergency
     */
    EmergencyResponseDto requestEmergency(Long patientId,EmergencyRequestDto requestDto);
}
