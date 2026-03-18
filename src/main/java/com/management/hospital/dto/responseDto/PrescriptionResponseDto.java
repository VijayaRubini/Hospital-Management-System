package com.management.hospital.dto.responseDto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class PrescriptionResponseDto {
    private Long id;
    private String medicine;
    private String instructions;
    private Integer prescriptionStatus;

}
