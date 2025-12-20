package com.smartcare.emergency.service;

import com.smartcare.emergency.dto.EmergencyResponseDto;
import org.springframework.data.domain.Page;

public interface EmergencyQueryService {

    Page<EmergencyResponseDto> getAllEmergencies();
}
