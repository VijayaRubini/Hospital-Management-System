package com.management.hospital.dto.requestDto;

import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
@AllArgsConstructor
@NoArgsConstructor
@Data
public class BillRequestDto {

    private Long id;
    private String billNumber;
    @NotNull(message = "Amount is mandatory")
    @Min(value = 0, message = "Amount must be greater than or equal to 0")
    private Double amount;
    @NotNull(message = "Payment mode is required")
    @Pattern(regexp = "^(CASH|CARD|UPI|NET_BANKING)$",
            message = "Payment mode must be CASH, CARD, UPI, or NET_BANKING")
    private String paymentMode;
    @NotNull(message="Date is required")
    @JsonFormat(pattern = "dd-MM-yyyy")
    private LocalDate paymentDate;
    // PAID, PENDING
    private Integer paymentStatus;

}
