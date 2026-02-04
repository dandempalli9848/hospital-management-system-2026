package com.hospital.database_Api.controllers;

import com.hospital.database_Api.enums.Specialization;
import com.hospital.database_Api.models.Doctor;
import com.hospital.database_Api.repositroy.DoctorRepositroy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.*;


import java.util.List;


@RestController
@RequestMapping("/db/api/doctor")
public class DoctorControllers {

    DoctorRepositroy doctorRepositroy;

    @Autowired
    public DoctorControllers( DoctorRepositroy doctorRepositroy){
        this.doctorRepositroy=doctorRepositroy;
            }

      @PostMapping("/save")
    public Doctor saveDoctor(@RequestBody Doctor doctor){
     return doctorRepositroy.save(doctor);
    }

    @GetMapping("/find/{id}")
    public Doctor findById(@PathVariable int id){
       return doctorRepositroy.findById(id).orElse(null);
    }

    @PutMapping("/update/{id}")
    public Doctor updateById(@PathVariable int id,@RequestBody Doctor doctor){
        Doctor excistingDoctor=doctorRepositroy.findById(id).orElse(null);
        excistingDoctor.setName(doctor.getName());
        excistingDoctor.setGender(doctor.getGender());
        excistingDoctor.setPhone(doctor.getPhone());
        excistingDoctor.setSpecialization(doctor.getSpecialization());
        excistingDoctor.setAvailability(doctor.isAvailability());
      return doctorRepositroy.save(excistingDoctor);
    }

    @GetMapping("/find/specialization/{specialization}")
    public List<Doctor> getDoctorBySpecialization(@PathVariable Specialization specialization){
         return doctorRepositroy.findBySpecialization(specialization);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteById(@PathVariable int id){
        doctorRepositroy.deleteById(id);
        return;
    }

}
