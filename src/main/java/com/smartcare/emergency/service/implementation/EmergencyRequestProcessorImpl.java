package com.smartcare.emergency.service.implementation;

import com.smartcare.emergency.dto.EmergencyRequestDto;
import com.smartcare.emergency.dto.EmergencyResponseDto;
import com.smartcare.emergency.model.Emergency;
import com.smartcare.emergency.repository.EmergencyRepository;
import com.smartcare.emergency.service.EmergencyRequestProcessor;
import com.smartcare.emergency.utils.LocationConverter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EmergencyRequestProcessorImpl implements EmergencyRequestProcessor {
    private final EmergencyRepository emergencyRepository;
    private final LocationConverter locationConverter;

    @Autowired
    public EmergencyRequestProcessorImpl(EmergencyRepository emergencyRepository, LocationConverter locationConverter) {
        this.emergencyRepository = emergencyRepository;
        this.locationConverter = locationConverter;
    }

    @Override
    public EmergencyResponseDto requestEmergency(EmergencyRequestDto requestDto) {

    }
}
