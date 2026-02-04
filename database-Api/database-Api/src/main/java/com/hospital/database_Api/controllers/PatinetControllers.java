package com.hospital.database_Api.controllers;

import com.hospital.database_Api.models.Patient;
import com.hospital.database_Api.repositroy.PatinetRepositroy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/db/api/patient")
public class PatinetControllers {

    PatinetRepositroy patinetRepositroy;
    @Autowired
    public PatinetControllers(PatinetRepositroy patinetRepositroy){
        this.patinetRepositroy=patinetRepositroy;
    }
    @PostMapping("/save")
    public Patient SavePatient(@RequestBody Patient patient){
      return  patinetRepositroy.save(patient);
    }

    @GetMapping("/find/{id}")
    public Patient FindById(@PathVariable int id){
       return patinetRepositroy.findById(id).orElse(null);
    }

    @PutMapping("/update/{id}")
    public Patient UpdatePatient(@PathVariable int id,@RequestBody Patient patient){
        Patient exestingPatient=patinetRepositroy.findById(id).orElse(null);
        exestingPatient.setName(patient.getName());
        exestingPatient.setAge(patient.getAge());
        exestingPatient.setGender(patient.getGender());
        exestingPatient.setPhone(patient.getPhone());
        exestingPatient.setAddress(patient.getAddress());
      return  patinetRepositroy.save(exestingPatient);
    }

    @DeleteMapping("/delete/{id}")
    public void DeleteById(@PathVariable int id){
        patinetRepositroy.deleteById(id);
        return;
    }
}
