package com.smartcare.emergency.service.implementation;

import com.smartcare.emergency.dto.EmergencyRequestDto;
import com.smartcare.emergency.dto.EmergencyResponseDto;
import com.smartcare.emergency.mapper.EmergencyMapper;
import com.smartcare.emergency.model.Emergency;
import com.smartcare.emergency.repository.EmergencyRepository;
import com.smartcare.emergency.service.EmergencyRequestProcessor;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.concurrent.CompletableFuture;

@Service
public class EmergencyRequestProcessorImpl implements EmergencyRequestProcessor {
    private final EmergencyRepository emergencyRepository;
    private final EmergencyMapper emergencyMapper;
    private final EmergencyNotificationImpl emergencyNotification;

    @Autowired
    public EmergencyRequestProcessorImpl(EmergencyRepository emergencyRepository, EmergencyMapper emergencyMapper, EmergencyNotificationImpl emergencyNotification) {
        this.emergencyRepository = emergencyRepository;
        this.emergencyMapper = emergencyMapper;
        this.emergencyNotification = emergencyNotification;
    }

    @Override
    public EmergencyResponseDto requestEmergency(EmergencyRequestDto requestDto) {
        // Map emergency:
        Emergency emergency = emergencyMapper.mapToEmergency(requestDto);

        // save the emergency:
        Emergency savedEmergency  = emergencyRepository.save(emergency);
        // notify the staff async:
        CompletableFuture.runAsync(()->{
            try {
                emergencyNotification.notifyNurses(savedEmergency.getRefNumber());
                emergencyNotification.notifyDoctors(savedEmergency.getRefNumber());
            }catch (RuntimeException exception){
                throw new RuntimeException(exception);
            }
        });
        // return response:
        return new EmergencyResponseDto(savedEmergency);
    }
}
