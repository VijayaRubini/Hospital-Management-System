package com.management.hospital.controller;

import com.management.hospital.dto.filterDto.DepartmentFilter;
import com.management.hospital.dto.requestDto.DepartmentRequestDto;
import com.management.hospital.service.DepartmentService;
import com.management.hospital.util.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/department")
public class DepartmentController {
    @Autowired
    private DepartmentService departmentService;

    @PostMapping
    public ResponseEntity<ApiResponse<Object>> createOrUpdateDepartment(@Valid @RequestBody DepartmentRequestDto departmentRequestDto) {
        return departmentService.createOrUpdateDepartment(departmentRequestDto);

    }

    @GetMapping
    public ResponseEntity<ApiResponse<Object>> getAllDepartments(@ModelAttribute DepartmentFilter departmentFilter) {
        return departmentService.getAllDepartment(departmentFilter);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Object>> getDepartmentById(@PathVariable Long id){
        return departmentService.getById(id);
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Object>> deleteDepartment(@PathVariable Long id) {
        return departmentService.softDeleteDepartment(id);
    }

}
