package com.management.hospital.dto.responseDto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class DepartmentResponseDto {
    private Long id;
    private String departmentName;
    private String description;
    private Integer departmentStatus;

}
