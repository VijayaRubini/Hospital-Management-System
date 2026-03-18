package com.management.hospital.service;

import com.management.hospital.dto.filterDto.PatientFilter;
import com.management.hospital.dto.requestDto.PatientRequestDto;
import com.management.hospital.dto.responseDto.PatientResponseDto;
import com.management.hospital.entity.Patient;
import com.management.hospital.exception.DuplicatePhoneException;
import com.management.hospital.exception.InvalidOperationException;
import com.management.hospital.exception.ResourceNotFoundException;
import com.management.hospital.repository.PatientRepository;
import com.management.hospital.util.ApiResponse;
import com.management.hospital.util.ApiStatus;
import com.management.hospital.util.ResponseUtil;
import jakarta.persistence.criteria.Predicate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class PatientService {
    @Autowired
    private PatientRepository patientRepository;

    public ResponseEntity<ApiResponse<Object>> createOrUpdatePatient(PatientRequestDto patientRequestDto){

        Patient patient;
        boolean isCreate;
        //update patient
        if (patientRequestDto.getId() != null) {
            patient = patientRepository.findById(patientRequestDto.getId()).orElseThrow(() -> new ResourceNotFoundException("Invalid patient id "));
            isCreate=false;
        }
        else {
            patient = new Patient();
            long count = patientRepository.count();
            String generatedId = "P-"+String.format("%04d",count+1);
            patient.setPatientId(generatedId);
            patientRepository.findByPhoneNumber(patientRequestDto.getPhoneNumber())
                    .ifPresent(p->{
                        throw new DuplicatePhoneException("Phone number already exists");
                    });
            isCreate=true;
        }

        patient.setPatientName(patientRequestDto.getPatientName());
        patient.setAge(patientRequestDto.getAge());
        patient.setGender(patientRequestDto.getGender());
        patient.setAddress(patientRequestDto.getAddress());
        patient.setPhoneNumber(patientRequestDto.getPhoneNumber());
        patient.setEmail(patientRequestDto.getEmail());

        Integer patientStatus = patientRequestDto.getPatientStatus();
        patient.setPatientStatus(patientStatus == null ? 1 : patientStatus);

        patientRepository.save(patient);

        return ResponseUtil.build(isCreate? ApiStatus.CREATED:ApiStatus.UPDATED,isCreate?"Patient details added":"patient details updated", null);

    }
    //get all patients except soft deleted
    public ResponseEntity<ApiResponse<Object>> getAllPatient(PatientFilter filter){

        Specification<Patient> spec = (root, query, cb) -> {
            Predicate predicate = cb.conjunction();

            if(filter.getPatientId()!=null && filter.getPatientId().isEmpty())
                predicate=cb.and(predicate,cb.equal(root.get("patientId"),filter.getPatientId()));

            if(filter.getPatientName()!=null&&filter.getPatientName().isEmpty())
                predicate=cb.and(predicate,cb.equal(root.get("patientName"),filter.getPatientName()));

            // Filter by gender if provided
            if (filter.getGender() != null && !filter.getGender().isEmpty()) {
                predicate = cb.and(predicate, cb.equal(root.get("gender"), filter.getGender()));
            }
            if(filter.getPhoneNumber()!=null&&filter.getPhoneNumber().isEmpty())
                predicate=cb.and(predicate,cb.equal(root.get("phoneNumber"),filter.getPhoneNumber()));

            if(filter.getEmail()!=null&&filter.getEmail().isEmpty())
                predicate=cb.and(predicate,cb.equal(root.get("email"),filter.getEmail()));

            // Filter by patientStatus if provided
            if (filter.getPatientStatus() != null) {
                predicate = cb.and(predicate, cb.equal(root.get("patientStatus"), filter.getPatientStatus()));
            }

            // Optional: always exclude deleted bills (if needed)
            predicate = cb.and(predicate, cb.notEqual(root.get("patientStatus"), -1));

            return predicate;
        };

        List<Patient> patientList=patientRepository.findAll(spec);
        List<PatientResponseDto> patientResponseDto=new ArrayList<>();
        if(!patientList.isEmpty()){
            for(Patient patient:patientList) {
                if (patient.getPatientStatus() != -1) {
                    PatientResponseDto dto = PatientResponseDto.builder()
                            .id(patient.getId())
                            .patientId((patient.getPatientId()))
                            .patientName(patient.getPatientName())
                            .age(patient.getAge())
                            .gender(patient.getGender())
                            .address(patient.getAddress())
                            .phoneNumber(patient.getPhoneNumber())
                            .email(patient.getEmail())
                            .patientStatus(patient.getPatientStatus())
                            .build();
                    patientResponseDto.add(dto);
                }
            }
        }

        return ResponseUtil.build(ApiStatus.SUCCESS,"All Patient details fetched",patientResponseDto);
    }


    public ResponseEntity<ApiResponse<Object>> getPatientById(Long id){
        Patient patient=patientRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Invalid patient id "+id));
        PatientResponseDto patientResponseDto=PatientResponseDto.builder()
                .id(patient.getId())
                .patientId((patient.getPatientId()))
                .patientName(patient.getPatientName())
                .age(patient.getAge())
                .gender(patient.getGender())
                .address(patient.getAddress())
                .phoneNumber(patient.getPhoneNumber())
                .email(patient.getEmail())
                .patientStatus(patient.getPatientStatus())
                .build();

        return ResponseUtil.build(ApiStatus.SUCCESS,"Patient details fetched",patientResponseDto);
    }

    public ResponseEntity<ApiResponse<Object>> softDeletePatient(Long id){
        Patient patient=patientRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Invalid patient id "+id));
        if(patient.getPatientStatus()==-1){
            throw new InvalidOperationException("Patient id already deleted");
        }
        patient.setPatientStatus(-1);
        patientRepository.save(patient);
        return ResponseUtil.build(ApiStatus.DELETED,"Patient details deleted successfully",null);
    }

}
