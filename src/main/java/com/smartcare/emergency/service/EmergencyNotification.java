package com.smartcare.emergency.service;

/**
 *
 */
public interface EmergencyNotification {
    /**
     *
     * @param emergencyRefNumber
     */
    void notifyNurses(String emergencyRefNumber);

    /**
     *
     * @param emergencyRefNumber
     */
    void notifyDoctors(String emergencyRefNumber);
}
