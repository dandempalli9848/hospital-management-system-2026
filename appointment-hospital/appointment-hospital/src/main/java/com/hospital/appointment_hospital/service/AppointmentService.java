package com.hospital.appointment_hospital.service;

import com.hospital.appointment_hospital.RequestDto.AppointmentRequestDto;
import com.hospital.appointment_hospital.connecters.AppointmentConnecter;
import com.hospital.appointment_hospital.convertors.AppointmentConvertor;
import com.hospital.appointment_hospital.model.Appointment;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class AppointmentService {

    AppointmentConvertor appointmentConvertor;
    AppointmentConnecter appointmentConnecter;
    @Autowired
    public AppointmentService(AppointmentConvertor appointmentConvertor,AppointmentConnecter appointmentConnecter){
        this.appointmentConvertor=appointmentConvertor;
        this.appointmentConnecter=appointmentConnecter;
    }

    public Appointment SaveAppointment(AppointmentRequestDto appointmentRequestDto){
        Appointment appointment=appointmentConvertor.ConvertAppointmentToAppointmentRequestDto(appointmentRequestDto);
        Appointment appointment1=appointmentConnecter.CallAppiontmentSaveEndPoint(appointmentRequestDto);
        return appointment1;
    }

    public Appointment FindAppointmentByid(int id){
        Appointment appointment=appointmentConnecter.CallFindAppointmentByIdEndPoint(id);
        return appointment;
    }

    public Appointment UpdateAppointmentById(int id,AppointmentRequestDto appointmentRequestDto){
        Appointment appointment=appointmentConnecter.CallUpdateAppointmentEndPoint(id,appointmentRequestDto);
        return appointment;
    }

    public Appointment DeleteAppointmentByid(int id){
        Appointment appointment=appointmentConnecter.CallDeleteAppointmentByIdEndPoint(id);
        return appointment;
    }
}
