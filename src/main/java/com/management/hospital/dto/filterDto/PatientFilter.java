package com.management.hospital.dto.filterDto;

import lombok.Data;

@Data
public class PatientFilter {

    private Long id;
    private String patientId;
    private String patientName;
    private Integer age;
    private String gender;
    private String phoneNumber;
    private String email;
    private Integer patientStatus;

}
