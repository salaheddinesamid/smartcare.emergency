package com.smartcare.emergency.service.implementation;

import com.smartcare.emergency.dto.EmergencyResponseDto;
import com.smartcare.emergency.service.EmergencyQueryService;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

@Service
public class EmergencyQueryServiceImpl implements EmergencyQueryService {
    @Override
    public Page<EmergencyResponseDto> getAllEmergencies() {
        return null;
    }
}
