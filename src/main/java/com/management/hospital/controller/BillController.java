package com.management.hospital.controller;

import com.management.hospital.dto.filterDto.BillFilter;
import com.management.hospital.dto.requestDto.BillRequestDto;
import com.management.hospital.service.BillService;
import com.management.hospital.util.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;



@RestController
@RequestMapping("/bill")
public class BillController {
    @Autowired
    private BillService billService;

    @PostMapping
    public ResponseEntity<ApiResponse<Object>> createBill(@Valid @RequestBody BillRequestDto billRequestDto) {
        return billService.createOrUpdateBill(billRequestDto);
        }

    @GetMapping
    public ResponseEntity<ApiResponse<Object>> getAllBills(@ModelAttribute BillFilter filter, Pageable pageable) {
        return billService.getAllBill(filter,pageable);
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Object>> getBillById(@PathVariable Long id){
        return billService.getById(id);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Object>> deleteBill(@PathVariable Long id) {
        return billService.softDeleteBill(id);
    }


}
