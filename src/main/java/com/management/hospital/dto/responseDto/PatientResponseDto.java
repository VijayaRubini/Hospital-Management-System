package com.management.hospital.dto.responseDto;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
@JsonPropertyOrder({"id","patientId","patientName","age","gender","address","phoneNumber","email","patientStatus"})
@Builder
public class PatientResponseDto {
    private Long id;
    private String patientId;
    private String patientName;
    private Integer age;
    private String gender;
    private String address;
    private String phoneNumber;
    private String email;
    private Integer patientStatus;

}
