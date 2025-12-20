package com.smartcare.emergency.repository;

import com.smartcare.emergency.model.Emergency;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmergencyRepository extends JpaRepository<Emergency,Long> {
    long countAllByPatientId(Integer patientId);
}
