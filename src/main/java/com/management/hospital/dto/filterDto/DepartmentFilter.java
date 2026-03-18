package com.management.hospital.dto.filterDto;

import lombok.Data;

@Data
public class DepartmentFilter {

    private Long id;
    private String departmentName;
    private String description;
    private Integer departmentStatus;

}
