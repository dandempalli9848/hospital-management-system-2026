package com.hospital.appointment_hospital.RequestDto;

import com.hospital.appointment_hospital.enums.AppointmentStatus;
import lombok.Data;

import java.time.LocalDate;

@Data
public class AppointmentRequestDto {

    private LocalDate appointmentdate;

    private AppointmentStatus status;

    private int patientid;

    private int doctorid;
}
