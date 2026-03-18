package com.management.hospital.dto.filterDto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
@AllArgsConstructor
@NoArgsConstructor
@Data
public class BillFilter {

    private Long id;
    private String billNumber;
    private Double amount;
    private String paymentMode;
    private LocalDate paymentDate;
    private Integer paymentStatus;

}
