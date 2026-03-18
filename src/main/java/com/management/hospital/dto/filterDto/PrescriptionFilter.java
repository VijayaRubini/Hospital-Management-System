package com.management.hospital.dto.filterDto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
public class PrescriptionFilter {

    private Long id;
    private String medicine;
    private String instructions;
    private Integer prescriptionStatus;

}
