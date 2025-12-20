package com.smartcare.emergency.service;

import com.smartcare.emergency.dto.EmergencyRequestDto;
import com.smartcare.emergency.dto.EmergencyResponseDto;

/**
 *
 */
public interface EmergencyRequestProcessor {
    /**
     *
     * @param requestDto
     * @return
     */
    EmergencyResponseDto requestEmergency(EmergencyRequestDto requestDto);
}
