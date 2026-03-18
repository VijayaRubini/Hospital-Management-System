package com.management.hospital.entity;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
@Table(name="patient")
public class Patient {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id")
    private Long id;
    @Column(unique = true,name="patient_id")
    private String patientId;
    @Column(name="patient_name")
    private String patientName;
    private Integer age;
    private String gender;
    private String address;
    @Column(name="phone_number",unique = true)
    private String phoneNumber;
    @Column(unique = true)
    private String email;
    @Column(name="patient_status")
    private Integer patientStatus;
    @ManyToOne
    @JoinColumn(name = "doctorId", referencedColumnName = "id")
    private Doctor doctor;



}
