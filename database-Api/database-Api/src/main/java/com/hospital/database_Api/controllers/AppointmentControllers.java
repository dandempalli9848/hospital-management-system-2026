package com.hospital.database_Api.controllers;

import com.hospital.database_Api.models.Appointment;
import com.hospital.database_Api.models.Doctor;
import com.hospital.database_Api.models.Patient;
import com.hospital.database_Api.repositroy.AppoinmentRepositroy;
import com.hospital.database_Api.repositroy.DoctorRepositroy;
import com.hospital.database_Api.repositroy.PatinetRepositroy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/db/api/appointment")
public class AppointmentControllers {

    AppoinmentRepositroy appoinmentRepositroy;


    @Autowired
    public AppointmentControllers(AppoinmentRepositroy appoinmentRepositroy){
     this.appoinmentRepositroy=appoinmentRepositroy;
    }

    @PostMapping("/save")
    public Appointment SaveAppointment(@RequestBody Appointment appointment){

        return appoinmentRepositroy.save(appointment);
    }

    @GetMapping("/find/{id}")
    public Appointment FindById(@PathVariable int id){
       return appoinmentRepositroy.findById(id).orElse(null);
    }

    @PutMapping("/update/{id}")
    public Appointment update(@PathVariable int id,@RequestBody Appointment appointment){
        Appointment existingAppointment=appoinmentRepositroy.findById(id).orElse(null);
        existingAppointment.setStatus(appointment.getStatus());
        existingAppointment.setAppointmentdate(appointment.getAppointmentdate());
        existingAppointment.setDoctorid(appointment.getDoctorid());
        existingAppointment.setPatientid(appointment.getPatientid());
       return appoinmentRepositroy.save(existingAppointment);
    }

    @DeleteMapping("delete/{id}")
    public void deleteById(@PathVariable int id){
        appoinmentRepositroy.deleteById(id);
        return;
    }
}
