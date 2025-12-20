package com.smartcare.emergency.service.implementation;

import com.smartcare.emergency.service.EmergencyNotification;
import org.springframework.stereotype.Component;

@Component
public class EmergencyNotificationImpl implements EmergencyNotification {
    @Override
    public void notifyNurses(String emergencyRefNumber) {

    }

    @Override
    public void notifyDoctors(String emergencyRefNumber) {

    }
}
