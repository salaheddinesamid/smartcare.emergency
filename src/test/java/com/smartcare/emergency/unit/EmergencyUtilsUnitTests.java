package com.smartcare.emergency.unit;

import com.smartcare.emergency.repository.EmergencyRepository;
import com.smartcare.emergency.utils.EmergencyRefNumberUtils;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

public class EmergencyUtilsUnitTests {

    @Mock
    private EmergencyRepository emergencyRepository;

    @InjectMocks
    private EmergencyRefNumberUtils emergencyRefNumberUtils;

    @Test
    void testGenerateEmergencyRefNumber(){

    }
}
