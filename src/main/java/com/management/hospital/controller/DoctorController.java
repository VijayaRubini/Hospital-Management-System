package com.management.hospital.controller;

import com.management.hospital.dto.filterDto.DoctorFilter;
import com.management.hospital.dto.requestDto.DoctorRequestDto;
import com.management.hospital.service.DoctorService;
import com.management.hospital.util.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/doctor")
public class DoctorController {
    @Autowired
    private DoctorService doctorService;

    @PostMapping
    public ResponseEntity<ApiResponse<Object>> createOrUpdateDoctor(@Valid @RequestBody DoctorRequestDto doctorRequestDto) {
        return doctorService.createOrUpdateDoctor(doctorRequestDto);
    }

    @GetMapping
    public ResponseEntity<ApiResponse<Object>> getAllDoctors(@ModelAttribute DoctorFilter doctorFilter) {
        return doctorService.getAllDoctor(doctorFilter);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Object>> getDoctorById(@PathVariable Long id){
        return doctorService.getById(id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Object>> deleteDoctor(@PathVariable Long id) {
        return doctorService.softDeleteDoctor(id);
    }

}
