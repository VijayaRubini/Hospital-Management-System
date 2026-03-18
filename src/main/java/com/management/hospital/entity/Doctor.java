package com.management.hospital.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name="doctor")
public class Doctor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "doctor_id",unique = true)
    private String doctorId;
    @Column(name="doctor_name")
    private String doctorName;
    private Integer age;
    private String specialization;
    @Column(unique = true)
    private String email;
    @Column(name = "doctor_status")
    private Integer doctorStatus;
    @OneToMany(mappedBy = "doctor", cascade = CascadeType.ALL)
    private List<Patient> patients;

}
