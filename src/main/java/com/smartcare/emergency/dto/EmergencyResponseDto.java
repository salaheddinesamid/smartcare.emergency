package com.smartcare.emergency.dto;

import com.smartcare.emergency.model.Emergency;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
public class EmergencyResponseDto {

    private Long id;
    private String fullName;
    private String type;
    private String location;
    private LocalDateTime issueDate;
    private String status;

    public EmergencyResponseDto(
            Emergency emergency
    ){

    }
}
