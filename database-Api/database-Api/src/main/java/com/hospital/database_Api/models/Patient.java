package com.hospital.database_Api.models;

import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.Data;

import java.util.List;

@Entity
@Data
@Table(name = "patient")
public class Patient {

    @Id
    @Column(name = "id",nullable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "patient_name",nullable = false)
    private String name;

    @Column(name = "age",nullable = false)
    private int age;

    @Column(name = "gender",nullable = false)
    private String gender;

    @Column(name = "mobile",nullable = false)
    private String phone;

    @Column(name = "address",nullable = false)
    private String address;

}
