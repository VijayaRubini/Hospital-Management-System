package com.management.hospital.dto.responseDto;


import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class BillResponseDto {

    private Long id;
    private String billNumber;
    private Double amount;
    private String paymentMode;
    @JsonFormat(pattern = "dd-MM-yyyy")
    private LocalDate paymentDate;
    // PAID, PENDING
    private Integer paymentStatus;

}
