package com.hospital.appointment_hospital.convertors;

import com.hospital.appointment_hospital.RequestDto.AppointmentRequestDto;
import com.hospital.appointment_hospital.model.Appointment;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class AppointmentConvertor {

    public Appointment ConvertAppointmentToAppointmentRequestDto(AppointmentRequestDto appointmentRequestDto){
        Appointment appointment=new Appointment();

        appointment.setAppointmentdate(appointmentRequestDto.getAppointmentdate());
        appointment.setStatus(appointmentRequestDto.getStatus());
        appointment.setDoctorid(appointmentRequestDto.getDoctorid());
        appointment.setPatientid(appointmentRequestDto.getPatientid());
        return appointment;
    }
}
