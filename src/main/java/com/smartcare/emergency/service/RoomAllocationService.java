package com.smartcare.emergency.service;

import com.smartcare.emergency.model.Emergency;

/**
 *
 */
public interface RoomAllocationService {
    /**
     *
     * @param emergency
     */
    void requestEmergencyAllocation(Emergency emergency);
}
