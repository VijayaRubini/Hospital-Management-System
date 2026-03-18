package com.management.hospital.service;

import com.management.hospital.dto.filterDto.BillFilter;
import com.management.hospital.dto.requestDto.BillRequestDto;
import com.management.hospital.dto.responseDto.BillResponseDto;
import com.management.hospital.dto.responseDto.PageResponseDto;
import com.management.hospital.entity.Bill;
import com.management.hospital.exception.InvalidOperationException;
import com.management.hospital.exception.ResourceNotFoundException;
import com.management.hospital.repository.BillRepository;
import com.management.hospital.util.ApiResponse;
import com.management.hospital.util.ApiStatus;
import com.management.hospital.util.ResponseUtil;
import jakarta.persistence.criteria.Predicate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;


@Service
public class BillService {

    @Autowired
    private BillRepository billRepository;

    public ResponseEntity<ApiResponse<Object>> createOrUpdateBill(BillRequestDto billRequestDto) {
        Bill bill;
        boolean isCreated;

        if (billRequestDto.getId() != null) {
            bill = billRepository.findById(billRequestDto.getId()).orElseThrow(() -> new ResourceNotFoundException("Invalid bill id"));
            isCreated = false;
        } else {
            bill = new Bill();
            long count = billRepository.count();
            String generatedId = "B-" + String.format("%05d", count + 1);
            bill.setBillNumber(generatedId);
            isCreated = true;
        }
        bill.setAmount(billRequestDto.getAmount());
        bill.setPaymentMode(billRequestDto.getPaymentMode());
        bill.setPaymentDate(billRequestDto.getPaymentDate());

        Integer paymentStatus = billRequestDto.getPaymentStatus();
        bill.setPaymentStatus(paymentStatus == null ? 1 : paymentStatus);

        billRepository.save(bill);

        return ResponseUtil.build(isCreated ? ApiStatus.CREATED : ApiStatus.UPDATED, isCreated ? "Bill is created successfully" : "Bill is updated successfully", null);
    }

    public ResponseEntity<ApiResponse<Object>> getById(Long id) {
        Bill bill = billRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Invalid bill id"));
        return ResponseUtil.build(ApiStatus.SUCCESS, "Bill details are fetched", bill);
    }

    public ResponseEntity<ApiResponse<Object>> getAllBill(BillFilter filter, Pageable pageable) {
        Specification<Bill> spec = (root, query, cb) -> {
            Predicate predicate = cb.conjunction();

            //filter bu id if provided
            if(filter.getId()!=null){
                predicate=cb.and(predicate, cb.equal(root.get("id"),filter.getId()));
            }
            //filter by billNumber if provided
            if(filter.getBillNumber()!=null && !filter.getBillNumber().isEmpty()){
                predicate=cb.and(predicate, cb.equal(root.get("billNumber"),filter.getBillNumber()));
            }
            // Filter by paymentMode if provided
            if (filter.getPaymentMode() != null && !filter.getPaymentMode().isEmpty()) {
                predicate = cb.and(predicate, cb.equal(root.get("paymentMode"), filter.getPaymentMode()));
            }

            // Filter by paymentDate if provided
            if (filter.getPaymentDate() != null) {
                predicate = cb.and(predicate, cb.equal(root.get("paymentDate"), filter.getPaymentDate()));
            }
            if(filter.getPaymentStatus()!=null){
                predicate=cb.and(predicate,cb.equal(root.get("paymentStatus"),filter.getPaymentStatus()));
            }

            // Optional: always exclude deleted bills (if needed)
            predicate = cb.and(predicate, cb.notEqual(root.get("paymentStatus"), -1));

            return predicate;
        };

        Page<Bill> billPage = billRepository.findAll(spec,pageable);

        List<BillResponseDto> billResponseDto = new ArrayList<>();
        if (!billPage.isEmpty()) {
            for (Bill bill : billPage.getContent()) {
                if (bill.getPaymentStatus() != -1) {
                    billResponseDto.add(new BillResponseDto(bill.getId(), bill.getBillNumber(), bill.getAmount(), bill.getPaymentMode(), bill.getPaymentDate(), bill.getPaymentStatus()));
                }
            }
        }

        PageResponseDto<BillResponseDto> pageResponse =
                new PageResponseDto<>(
                        billResponseDto,
                        billPage.getNumber(),
                        billPage.getSize(),
                        billPage.getTotalElements(),
                        billPage.getTotalPages(),
                        billPage.isLast()
                );

        return ResponseUtil.build(ApiStatus.SUCCESS, "All bill details are fetched", pageResponse);
    }

    public ResponseEntity<ApiResponse<Object>> softDeleteBill(Long id) {
        Bill bill = billRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Invalid bill id : " + id));
        if (bill.getPaymentStatus() == -1) {
            throw new InvalidOperationException("Bill id already deleted");
        }
        bill.setPaymentStatus(-1);
        billRepository.save(bill);
        return ResponseUtil.build(ApiStatus.DELETED, "Bill details are soft deleted", null);
    }

}
