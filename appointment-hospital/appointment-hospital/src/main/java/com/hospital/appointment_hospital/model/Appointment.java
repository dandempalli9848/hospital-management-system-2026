package com.hospital.appointment_hospital.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.hospital.appointment_hospital.enums.AppointmentStatus;
import lombok.Data;

import java.time.LocalDate;
import java.util.UUID;

@Data
public class Appointment {

    private LocalDate appointmentdate;

    private AppointmentStatus status;

    private int patientid;

    private int doctorid;


}
