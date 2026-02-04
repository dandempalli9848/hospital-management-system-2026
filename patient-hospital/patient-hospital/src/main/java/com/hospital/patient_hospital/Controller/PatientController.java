package com.hospital.patient_hospital.Controller;

import com.hospital.patient_hospital.model.Patient;
import com.hospital.patient_hospital.requestDto.PatientRequestDto;
import com.hospital.patient_hospital.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/db/api/patient")
public class PatientController {

    PatientService patientService;
    @Autowired
    public PatientController(PatientService patientService){
        this.patientService=patientService;
    }

    @PostMapping("/save")
    public Patient SavePatient(@RequestBody PatientRequestDto patientRequestDto){
        Patient patient= patientService.SavePatient(patientRequestDto);
        return patient;
    }

    @GetMapping("/find/{id}")
    public Patient FindPatientByid(@PathVariable int id){
        Patient patient=patientService.findPatientById(id);
        return patient;
    }

    @PutMapping("update/{id}")
    public Patient UpdatePatient(@PathVariable int id,@RequestBody PatientRequestDto patientRequestDto){
        Patient patient=patientService.UpdatePatientById(id,patientRequestDto);
        return patient;
    }

    @DeleteMapping("/delete/{id}")
    public Patient DeleteDoctorByid(@PathVariable int id){
        Patient patient=patientService.DeletePatientByid(id);
        return patient;

    }
}
