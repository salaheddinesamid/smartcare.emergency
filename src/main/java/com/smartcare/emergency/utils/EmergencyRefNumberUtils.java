package com.smartcare.emergency.utils;

import com.smartcare.emergency.model.Emergency;
import com.smartcare.emergency.repository.EmergencyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

/**
 *
 */
@Component
public class EmergencyRefNumberUtils {
    private final EmergencyRepository emergencyRepository;

    @Autowired
    public EmergencyRefNumberUtils(EmergencyRepository emergencyRepository) {
        this.emergencyRepository = emergencyRepository;
    }

    /**
     *
     * @param emergency
     * @return
     */
    public String generateRefNumber(
            Emergency emergency
    ){

        String prefix = "SMC-EM";
        LocalDate localDate = LocalDate.now();
        long countByPatient = emergencyRepository
                .countAllByPatientId(emergency.getPatientId());

        return String.format("%s-%s-%s", prefix, localDate,countByPatient);
    }
}
