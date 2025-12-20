package com.smartcare.emergency.mapper;

import com.smartcare.emergency.dto.EmergencyRequestDto;
import com.smartcare.emergency.model.Emergency;
import com.smartcare.emergency.utils.EmergencyRefNumberUtils;
import com.smartcare.emergency.utils.LocationConverter;
import org.springframework.stereotype.Component;

@Component
public class EmergencyMapper {

    private final LocationConverter locationConverter;
    private final EmergencyRefNumberUtils emergencyRefNumberUtils;

    public EmergencyMapper(LocationConverter locationConverter, EmergencyRefNumberUtils emergencyRefNumberUtils) {
        this.locationConverter = locationConverter;
        this.emergencyRefNumberUtils = emergencyRefNumberUtils;
    }
    public Emergency mapToEmergency(EmergencyRequestDto requestDto){
        // create new emergency:
        Emergency emergency = new Emergency();
        String locationDetails = locationConverter.convert(requestDto.getLocationDetails());
        emergency.setLocation(locationDetails);
        emergency.setPatientId(requestDto.getPatientId());
        emergency.setIssueDate(requestDto.getTimestamp());
        emergency.setRefNumber(emergencyRefNumberUtils.generateRefNumber(emergency));

        return emergency;
    }


}
