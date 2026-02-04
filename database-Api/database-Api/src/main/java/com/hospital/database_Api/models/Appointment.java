package com.hospital.database_Api.models;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.hospital.database_Api.enums.AppointmentStatus;
import jakarta.persistence.*;
import lombok.Data;
import org.springframework.data.annotation.CreatedDate;

import java.time.LocalDate;


@Entity
@Table(name = "appointment")
@Data
public class Appointment {

    @Id
    @Column(name = "id",nullable = false)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;


    @CreatedDate
   @Column(name = "appointment_date",nullable = false)
    private LocalDate appointmentdate;

   @Column(name = "status",nullable = false)
   @Enumerated(EnumType.STRING)
   private AppointmentStatus status;


   @JoinColumn(name = "patient_id", nullable = false)
   private int patientid;


   @JoinColumn(name = "doctor_id", nullable = false)
   private int doctorid;

}
