package com.smartcare.emergency.unit;

import com.smartcare.emergency.dto.EmergencyRequestDto;
import com.smartcare.emergency.dto.LocationDetails;
import com.smartcare.emergency.mapper.EmergencyMapper;
import com.smartcare.emergency.repository.EmergencyRepository;
import com.smartcare.emergency.service.implementation.EmergencyRequestProcessorImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;

public class EmergencyProcessorUnitTest {

    @Mock
    private EmergencyRepository emergencyRepository;

    @Mock
    private EmergencyMapper emergencyMapper;

    @InjectMocks
    private EmergencyRequestProcessorImpl emergencyRequestProcessor;

    @BeforeEach
    void setUp(){
        MockitoAnnotations.openMocks(this);
    }

    @Test
    void testRequestEmergencySuccess(){

        // Arrange:
        EmergencyRequestDto requestDto = new EmergencyRequestDto();
        LocationDetails locationDetails = new LocationDetails();
        locationDetails.setLatitude(182.2);
        locationDetails.setLongitude(45.9);
        requestDto.setLocationDetails(locationDetails);
        requestDto.setPatientId(1);
        requestDto.setTimestamp(LocalDateTime.now());
        requestDto.setVitals(null);
        // Act:
        emergencyRequestProcessor.requestEmergency(requestDto);
        // Verify
        verify(emergencyRepository, times(1)).save(any());
    }
}
