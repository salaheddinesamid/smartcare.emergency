package com.smartcare.emergency.service.implementation;

import com.smartcare.emergency.dto.EmergencyRequestDto;
import com.smartcare.emergency.dto.EmergencyResponseDto;
import com.smartcare.emergency.dto.PatientDetails;
import com.smartcare.emergency.model.Emergency;
import com.smartcare.emergency.repository.EmergencyRepository;
import com.smartcare.emergency.service.EmergencyService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;

@Service
@Slf4j
public class EmergencyServiceImpl implements EmergencyService {

    @Value("${services.patient}")
    private String PATIENT_SERVICE;
    private final EmergencyRepository emergencyRepository;
    private final RestTemplate restTemplate;

    @Autowired
    public EmergencyServiceImpl(EmergencyRepository emergencyRepository, RestTemplate restTemplate) {
        this.emergencyRepository = emergencyRepository;
        this.restTemplate = restTemplate;
    }

    @Override
    @Async
    public EmergencyResponseDto requestEmergency(Long patientId,EmergencyRequestDto requestDto) {

        // Fetch patient details if exists:
        PatientDetails patient = getPatientDetails(patientId);
        // create new emergency:
        Emergency emergency = new Emergency();
        emergency.setFullName(requestDto.getFullName());
        emergency.setPatientId(patient.getPatientId());
        emergency.setIssueDate(LocalDateTime.now());
        emergency.setLocation(requestDto.getLocation());
        String refNumber = generateEmergencyRefNumber(
                requestDto.getFullName(),
                LocalDateTime.now()
        );
        emergency.setRefNumber(refNumber);
        Emergency savedEmergency =  emergencyRepository.save(emergency);

        // allocate a room:
        allocateRoom();
        // notify the staff:
        notifyAvailableStaff();

        log.info(String.format("New Emergency created with Reference N°: %s",refNumber));

        return new EmergencyResponseDto(
                savedEmergency
        );

    }

    // this function automatically allocate available room for emergency:
    private void allocateRoom(){}

    // this function automatically notify doctors and nurses:
    private void notifyAvailableStaff(){}

    private String generateEmergencyRefNumber(String fullName, LocalDateTime dateTime){
        return String.format("EM-%s%s",fullName.hashCode(),dateTime.hashCode());
    }

    // This method fetch patient details from the service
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
