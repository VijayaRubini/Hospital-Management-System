package com.management.hospital.controller;

import com.management.hospital.dto.filterDto.PatientFilter;
import com.management.hospital.dto.requestDto.PatientRequestDto;
import com.management.hospital.service.PatientService;
import com.management.hospital.util.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/patient")
public class PatientController {
    @Autowired
    private PatientService patientService;

    @PostMapping
    public ResponseEntity<ApiResponse<Object>> createOrUpdatePatients(@Valid @RequestBody PatientRequestDto patientRequestDto){
        return patientService.createOrUpdatePatient(patientRequestDto);
    }

    @GetMapping
    public ResponseEntity<ApiResponse<Object>> getAllPatients(@ModelAttribute PatientFilter patientFilter){
        return patientService.getAllPatient(patientFilter);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Object>> getPatientById(@PathVariable Long id){
        return patientService.getPatientById(id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Object>> deletePatientById(@PathVariable Long id){
        return patientService.softDeletePatient(id);
    }

}
