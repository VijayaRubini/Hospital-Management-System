package com.management.hospital.dto.filterDto;

import lombok.Data;

@Data
public class DoctorFilter {
    private Long id;
    private String doctorId;
    private String doctorName;
    private Integer age;
    private String specialization;
    private String email;
    private Integer doctorStatus;

}
