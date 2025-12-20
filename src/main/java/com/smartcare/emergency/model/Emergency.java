package com.smartcare.emergency.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Table(name = "emergency_requests")
public class Emergency {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long emergencyId;

    @Column(name = "patient_id", nullable = true)
    private Integer patientId;

    @Column(name = "full_name")
    private String fullName;

    @Column(name = "phone")
    private String phoneNumber;

    @Column(name = "reference_number",unique = true)
    private String refNumber;

    @Column(name = "issue_date")
    private LocalDateTime issueDate;

    @Column(name = "location")
    private String location;

    @Column(name = "resolved")
    private boolean resolved;

    @Column(name = "status")
    private EmergencyStatus status;

    @PrePersist
    void prePersist(){
        if (resolved){
            status = EmergencyStatus.RESOLVED;
        }
    }
}
