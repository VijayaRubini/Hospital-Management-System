package com.management.hospital.dto.requestDto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class DoctorRequestDto {

    private Long id;
    private String doctorId;
    @NotBlank(message = "Doctor name is required")
    private String doctorName;
    @NotNull(message = "Doctor age is required")
    private Integer age;
    @NotBlank(message = "Doctor specialization is required")
    private String specialization;
    @Email(message = "Invalid email id")
    @NotBlank(message = "Doctor Email id is required")
    private String email;
    private Integer doctorStatus;

}
