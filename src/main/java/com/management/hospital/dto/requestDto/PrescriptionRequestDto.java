package com.management.hospital.dto.requestDto;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@AllArgsConstructor
@NoArgsConstructor
@Data
public class PrescriptionRequestDto {

        private Long id;
        @NotBlank(message = "Medicine name is required")
        private String medicine;
        @NotBlank(message = "Medicine instruction is required")
        private String instructions;
        private Integer prescriptionStatus;

}
