package com.smartcare.emergency.unit;

import com.smartcare.emergency.repository.EmergencyRepository;
import com.smartcare.emergency.utils.EmergencyRefNumberUtils;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;

public class EmergencyUtilsUnitTests {

    @Mock
    private EmergencyRepository emergencyRepository;

    @InjectMocks
    private EmergencyRefNumberUtils emergencyRefNumberUtils;

    @Test
    void testGenerateEmergencyRefNumber(){

    }
}
