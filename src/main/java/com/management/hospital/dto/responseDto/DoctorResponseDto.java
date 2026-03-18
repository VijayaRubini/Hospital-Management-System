package com.management.hospital.dto.responseDto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class DoctorResponseDto {
    private Long id;
    private String doctorId;
    private String doctorName;
    private Integer age;
    private String specialization;
    private String email;
    private Integer doctorStatus;

}
