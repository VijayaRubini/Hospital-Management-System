package com.management.hospital.service;

import com.management.hospital.dto.filterDto.DoctorFilter;
import com.management.hospital.dto.requestDto.DoctorRequestDto;
import com.management.hospital.dto.responseDto.DoctorResponseDto;
import com.management.hospital.entity.Doctor;
import com.management.hospital.exception.InvalidOperationException;
import com.management.hospital.exception.ResourceNotFoundException;
import com.management.hospital.repository.DoctorRepository;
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
public class DoctorService {
    @Autowired
    private DoctorRepository doctorRepository;

    public ResponseEntity<ApiResponse<Object>> createOrUpdateDoctor(@Valid DoctorRequestDto doctorRequestDto) {
        Doctor doctor;
        boolean isCreated;

        if(doctorRequestDto.getId()!= null){
            doctor=doctorRepository.findById(doctorRequestDto.getId()) .orElseThrow(()->new ResourceNotFoundException("Invalid doctor id"));
            isCreated=false;
        }
        else{
            doctor=new Doctor();
            long count = doctorRepository.count();
            String generatedId = "D-" + String.format("%03d", count + 1);
            doctor.setDoctorId(generatedId);
            isCreated = true;
        }
        doctor.setDoctorName(doctorRequestDto.getDoctorName());
        doctor.setAge(doctorRequestDto.getAge());
        doctor.setSpecialization(doctorRequestDto.getSpecialization());
        doctor.setEmail(doctorRequestDto.getEmail());

        Integer doctorStatus = doctorRequestDto.getDoctorStatus();
        doctor.setDoctorStatus(doctorStatus == null ? 1 : doctorStatus);

        doctorRepository.save(doctor);


        return ResponseUtil.build(isCreated? ApiStatus.CREATED:ApiStatus.UPDATED,isCreated?"Doctor is created successfully":"Doctor is updated successfully",null);

    }

    public ResponseEntity<ApiResponse<Object>> getAllDoctor(DoctorFilter filter) {
        Specification<Doctor> spec = (root, query, cb) -> {
            Predicate predicate = cb.conjunction();


            if(filter.getDoctorId()!=null && !filter.getDoctorId().isEmpty())
                predicate=cb.and(predicate,cb.equal(root.get("doctorId"),filter.getDoctorId()));

            if(filter.getDoctorName()!=null && !filter.getDoctorName().isEmpty())
                predicate=cb.and(predicate,cb.equal(root.get("doctorName"),filter.getDoctorName()));

            // Filter by specialization if provided
            if (filter.getSpecialization() != null && !filter.getSpecialization().isEmpty())
                predicate = cb.and(predicate, cb.equal(root.get("specialization"), filter.getSpecialization()));

            // Optional: always exclude deleted staus (if needed)
            predicate = cb.and(predicate, cb.notEqual(root.get("doctorStatus"), -1));

            return predicate;
        };

        List<Doctor> doctorList= doctorRepository.findAll(spec);
        List<DoctorResponseDto> doctorResponseDto=new ArrayList<>();
        if(!doctorList.isEmpty()) {
            for (Doctor doctor : doctorList) {
                if (doctor.getDoctorStatus() != -1) {
                    doctorResponseDto.add(new DoctorResponseDto(doctor.getId(), doctor.getDoctorId(), doctor.getDoctorName(),doctor.getAge(),doctor.getSpecialization(), doctor.getEmail(), doctor.getDoctorStatus()));
                }
            }
        }

        return ResponseUtil.build(ApiStatus.SUCCESS,"All doctor details are fetched",doctorResponseDto);

    }

    public ResponseEntity<ApiResponse<Object>> getById(Long id) {
        Doctor doctor=doctorRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Invalid doctor id"));
        return ResponseUtil.build(ApiStatus.SUCCESS,"Doctor details are fetched",doctor);

    }

    public ResponseEntity<ApiResponse<Object>> softDeleteDoctor(Long id) {
        Doctor doctor=doctorRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Invalid doctor id : " +id));
        if(doctor.getDoctorStatus()==-1){
            throw new InvalidOperationException("Doctor id is already deleted");
        }
        doctor.setDoctorStatus(-1);
        doctorRepository.save(doctor);
        return ResponseUtil.build(ApiStatus.DELETED,"Doctor details are soft deleted",null);

    }

}

