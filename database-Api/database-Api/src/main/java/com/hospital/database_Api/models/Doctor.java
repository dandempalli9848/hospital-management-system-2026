package com.hospital.database_Api.models;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.hospital.database_Api.enums.Specialization;
import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Data
@Table(name = "doctor")
public class Doctor {

    @Id
    @Column(name = "id", nullable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "doctor_name",nullable = false)
    private String name;

    @Column(name = "specialization",nullable = false)
    @Enumerated(EnumType.STRING)
    private Specialization specialization;

    @Column(name = "gender",nullable = false)
    private String gender;

    @Column(name = "mobile",nullable = false)
    private String phone;

    @Column(name = "is_availability",nullable = false)
    private boolean availability;


}
