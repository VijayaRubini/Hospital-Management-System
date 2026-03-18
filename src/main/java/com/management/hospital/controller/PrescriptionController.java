package com.management.hospital.controller;

import com.management.hospital.dto.filterDto.PrescriptionFilter;
import com.management.hospital.dto.requestDto.PrescriptionRequestDto;
import com.management.hospital.service.PrescriptionService;
import com.management.hospital.util.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/prescription")
public class PrescriptionController {
    @Autowired
    private PrescriptionService prescriptionService;

    @PostMapping
    public ResponseEntity<ApiResponse<Object>> createOrUpdatePrescription(@Valid @RequestBody PrescriptionRequestDto prescriptionRequestDto) {
        return prescriptionService.createOrUpdatePrescription(prescriptionRequestDto);

    }

    @GetMapping
    public ResponseEntity<ApiResponse<Object>> getAllPrescription(@ModelAttribute PrescriptionFilter prescriptionFilter) {
        return prescriptionService.getAllPrescription(prescriptionFilter);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Object>> getPrescriptionById(@PathVariable Long id){
        return prescriptionService.getById(id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Object>> deletePrescription(@PathVariable Long id) {
        return prescriptionService.softDeletePrescription(id);
    }



}
