package com.smartcare.emergency.utils;

import com.smartcare.emergency.dto.PatientDetails;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class PatientService {
    @Value("${services.patient}")
    private String PATIENT_SERVICE;
    private final RestTemplate restTemplate;

    @Autowired
    public PatientService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    private PatientDetails getPatientDetails(Long id){

        String uri = String.format("%s%s%s",PATIENT_SERVICE,"/api/patient-management/get?patientId=",id);
        ResponseEntity<PatientDetails> response  =
                restTemplate.exchange(
                        uri,
                        HttpMethod.GET,
                        null,
                        PatientDetails.class
                );

        return response.getBody();
    }
}
