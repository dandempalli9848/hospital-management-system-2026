package com.hospital.appointment_hospital.controller;

import com.hospital.appointment_hospital.RequestDto.AppointmentRequestDto;
import com.hospital.appointment_hospital.model.Appointment;
import com.hospital.appointment_hospital.service.AppointmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/db/api/appointment")
public class AppointmentController {

    AppointmentService appointmentService;
    @Autowired
    public AppointmentController(AppointmentService appointmentService){
        this.appointmentService=appointmentService;
    }

    @PostMapping("/save")
    public Appointment SaveAppointment(@RequestBody AppointmentRequestDto appointmentRequestDto){
        Appointment appointment=appointmentService.SaveAppointment(appointmentRequestDto);
        return appointment;
    }

    @GetMapping("/find/{id}")
    public Appointment findAppointmentByid(@PathVariable int id){
        Appointment appointment=appointmentService.FindAppointmentByid(id);
        return appointment;
    }

    @PutMapping("/update/{id}")
    public Appointment updateAppointmentByid(@PathVariable int id,@RequestBody AppointmentRequestDto appointmentRequestDto){
        Appointment appointment=appointmentService.UpdateAppointmentById(id,appointmentRequestDto);
        return appointment;
    }

    @DeleteMapping("/delete/{id}")
    public Appointment DeleteAppointmentById(@PathVariable int id){
        Appointment appointment=appointmentService.DeleteAppointmentByid(id);
        return appointment;
    }
}
