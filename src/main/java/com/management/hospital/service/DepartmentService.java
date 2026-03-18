package com.management.hospital.service;

import com.management.hospital.dto.filterDto.DepartmentFilter;
import com.management.hospital.dto.requestDto.DepartmentRequestDto;
import com.management.hospital.dto.responseDto.DepartmentResponseDto;
import com.management.hospital.entity.Department;
import com.management.hospital.exception.InvalidOperationException;
import com.management.hospital.exception.ResourceNotFoundException;
import com.management.hospital.repository.DepartmentRepository;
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
public class DepartmentService {
    @Autowired
    private DepartmentRepository departmentRepository;

    public ResponseEntity<ApiResponse<Object>> createOrUpdateDepartment(@Valid DepartmentRequestDto departmentRequestDto) {
        Department department;
        boolean isCreated;

        if(departmentRequestDto.getId()!= null){
            department=departmentRepository.findById(departmentRequestDto.getId()) .orElseThrow(()->new ResourceNotFoundException("Invalid department id"));
            isCreated=false;
        }
        else{
            department=new Department();
            isCreated=true;
        }
        department.setDepartmentName(departmentRequestDto.getDepartmentName());
        department.setDescription(departmentRequestDto.getDescription());

        Integer departmentStatus = departmentRequestDto.getDepartmentStatus();
        department.setDepartmentStatus(departmentStatus == null ? 1 : departmentStatus);

        departmentRepository.save(department);

        return ResponseUtil.build(isCreated? ApiStatus.CREATED:ApiStatus.UPDATED,isCreated?"Department is created successfully":"Department is updated successfully",null);

    }

    public ResponseEntity<ApiResponse<Object>> getAllDepartment(DepartmentFilter filter) {
        Specification<Department> spec = (root, query, cb) -> {
            Predicate predicate = cb.conjunction();

            if(filter.getDepartmentName()!=null && !filter.getDepartmentName().isEmpty())
                predicate=cb.and(predicate,cb.equal(root.get("departmentName"),filter.getDepartmentName()));

            // Filter by departmentStatus if provided
            if (filter.getDepartmentStatus() != null)
                predicate = cb.and(predicate, cb.equal(root.get("departmentStatus"), filter.getDepartmentStatus()));

            // Optional: always exclude deleted staus (if needed)
            predicate = cb.and(predicate, cb.notEqual(root.get("departmentStatus"), -1));

            return predicate;
        };

        List<Department> departmentList= departmentRepository.findAll(spec);
        List<DepartmentResponseDto> departmentResponseDto=new ArrayList<>();
        if(!departmentList.isEmpty()) {
            for (Department department : departmentList) {
                if (department.getDepartmentStatus() != -1) {
                    departmentResponseDto.add(new DepartmentResponseDto(department.getId(), department.getDepartmentName(),department.getDescription(),department.getDepartmentStatus()));
                }
            }
        }

        return ResponseUtil.build(ApiStatus.SUCCESS,"All department details are fetched",departmentResponseDto);

    }

    public ResponseEntity<ApiResponse<Object>> getById(Long id) {
        Department department=departmentRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Invalid department id"));
        return ResponseUtil.build(ApiStatus.SUCCESS,"Department details are fetched",department);

    }

    public ResponseEntity<ApiResponse<Object>> softDeleteDepartment(Long id) {
        Department department=departmentRepository.findById(id).orElseThrow(()->new ResourceNotFoundException("Invalid department id : " +id));
        if(department.getDepartmentStatus()==-1){
            throw new InvalidOperationException("Department id already deleted");
        }
        department.setDepartmentStatus(-1);
        departmentRepository.save(department);
        return ResponseUtil.build(ApiStatus.DELETED,"Department details are soft deleted",null);

    }


}
