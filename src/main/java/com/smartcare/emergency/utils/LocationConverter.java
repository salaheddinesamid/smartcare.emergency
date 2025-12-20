package com.smartcare.emergency.utils;

import com.smartcare.emergency.dto.LocationDetails;
import org.springframework.stereotype.Component;

/**
 *
 */
@Component
public class LocationConverter {

    /**
     * This method converts the location details (longitude, latitude) to a readable string.
     * @param locationDetails
     * @return
     */
    public String convert(LocationDetails locationDetails){
        return String.format("[%s,%s]",locationDetails.getLongitude(), locationDetails.getLatitude());
    }
}
