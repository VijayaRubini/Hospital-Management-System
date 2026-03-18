package com.management.hospital.entity;

import jakarta.persistence.*;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "bill")
public class Bill {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(unique = true,name = "bill_number")
    private String billNumber;
    private Double amount;
    @Column(name = "payment_mode")
    private String paymentMode;
    @Column(name = "payment_date")
    private LocalDate paymentDate;
    // PAID, PENDING,deleted
    @Column(name = "payment_status")
    private Integer paymentStatus;
}
