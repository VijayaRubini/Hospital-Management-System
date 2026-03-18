package com.management.hospital.service;

import com.management.hospital.dto.filterDto.PrescriptionFilter;
import com.management.hospital.dto.requestDto.PrescriptionRequestDto;
import com.management.hospital.dto.responseDto.PrescriptionResponseDto;
import com.management.hospital.entity.Prescription;
import com.management.hospital.exception.InvalidOperationException;
import com.management.hospital.exception.ResourceNotFoundException;
import com.management.hospital.repository.PrescriptionRepository;
import com.management.hospital.util.ApiResponse;
import com.management.hospital.util.ApiStatus;
import com.management.hospital.util.ResponseUtil;
import jakarta.persistence.criteria.Predicate;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PrescriptionService {
    @Autowired
    private PrescriptionRepository prescriptionRepository;

    public ResponseEntity<ApiResponse<Object>> createOrUpdatePrescription(@Valid PrescriptionRequestDto prescriptionRequestDto) {

        Prescription prescription;
        boolean isCreated;

        if (prescriptionRequestDto.getId() != null) {
            prescription = prescriptionRepository.findById(prescriptionRequestDto.getId()).orElseThrow(() -> new ResourceNotFoundException("Invalid prescription id"));
            isCreated=false;
        } else {
            prescription = new Prescription();
            isCreated=true;
        }
        prescription.setMedicine(prescriptionRequestDto.getMedicine());
        prescription.setInstructions(prescriptionRequestDto.getInstructions());

        Integer prescriptionStatus = prescriptionRequestDto.getPrescriptionStatus();
        prescription.setPrescriptionStatus(prescriptionStatus == null ? 1 : prescriptionStatus);

        prescriptionRepository.save(prescription);

        return ResponseUtil.build(isCreated ? ApiStatus.CREATED : ApiStatus.UPDATED, isCreated ? "Prescription is created successfully" : "Prescription is updated successfully", null);

    }

    public ResponseEntity<ApiResponse<Object>> getAllPrescription(PrescriptionFilter filter) {
        Specification<Prescription> spec = (root, query, cb) -> {
            Predicate predicate = cb.conjunction();


            // Filter by medicine if provided
            if (filter.getMedicine() != null && !filter.getMedicine().isEmpty())
                predicate = cb.and(predicate, cb.equal(root.get("medicine"), filter.getMedicine()));


            if (filter.getPrescriptionStatus() != null)
                predicate = cb.and(predicate, cb.equal(root.get("medicine"), filter.getPrescriptionStatus()));


            // Optional: always exclude deleted bills (if needed)
            predicate = cb.and(predicate, cb.notEqual(root.get("prescriptionStatus"), -1));

            return predicate;
        };

        List<Prescription> prescriptionList = prescriptionRepository.findAll(spec);
        List<PrescriptionResponseDto> prescriptionResponseDto = new ArrayList<>();
        if (!prescriptionList.isEmpty()) {
            for (Prescription prescription : prescriptionList) {
                if (prescription.getPrescriptionStatus() != -1) {
                    prescriptionResponseDto.add(new PrescriptionResponseDto(prescription.getId(), prescription.getMedicine(), prescription.getInstructions(), prescription.getPrescriptionStatus()));
                }
            }
        }

        return ResponseUtil.build(ApiStatus.SUCCESS, "All prescription details are fetched", prescriptionResponseDto);

    }

    public ResponseEntity<ApiResponse<Object>> getById(Long id) {
        Prescription prescription = prescriptionRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Invalid prescription id"));
        return ResponseUtil.build(ApiStatus.SUCCESS, "Prescription details are fetched", prescription);

    }

    public ResponseEntity<ApiResponse<Object>> softDeletePrescription(Long id) {
        Prescription prescription = prescriptionRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Invalid prescription id : " + id));
        if (prescription.getPrescriptionStatus() == -1) {
            throw new InvalidOperationException("Prescription id is already deleted");
        }
        prescription.setPrescriptionStatus(-1);
        prescriptionRepository.save(prescription);
        return ResponseUtil.build(ApiStatus.DELETED, "Prescription details are soft deleted", null);

    }

}


