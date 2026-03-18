package com.management.hospital.dto.requestDto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class PatientRequestDto {

    private Long id;
    private String patientId;
    @NotBlank(message = "Patient name is required")
    private String patientName;
    @NotNull(message = "Patient age is required")
    private Integer age;
    @NotBlank(message = "Patient gender is required")
    @Pattern(regexp = "^Male|Female|Others$",message = "Enter Male,Female or Others as gender")
    private String gender;
    private String address;
    @NotBlank(message = "Patient phone number is required")
    @Pattern(regexp = "^[6-9][0-9]{9}$",message = "Enter a valid phone number")
    private String phoneNumber;
    @Email(message = "Invalid email id")
    @NotBlank(message = "Patient Email id is required")
    private String email;
    private Integer patientStatus;

}
