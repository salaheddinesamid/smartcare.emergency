package com.smartcare.emergency.mapper;

import com.smartcare.emergency.dto.EmergencyRequestDto;
import com.smartcare.emergency.model.Emergency;
import com.smartcare.emergency.utils.LocationConverter;
import org.springframework.stereotype.Component;

@Component
public class EmergencyMapper {

    private final LocationConverter locationConverter;

    public EmergencyMapper(LocationConverter locationConverter) {
        this.locationConverter = locationConverter;
    }
    public Emergency mapToEmergency(EmergencyRequestDto requestDto){
        // create new emergency:
        Emergency emergency = new Emergency();
        String locationDetails = locationConverter.convert(requestDto.getLocation());
        emergency.setLocation(locationDetails);
        emergency.setPatientId(requestDto.getPatientId());
    }


}
