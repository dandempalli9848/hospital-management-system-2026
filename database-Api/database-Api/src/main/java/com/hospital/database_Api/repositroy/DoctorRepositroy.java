package com.hospital.database_Api.repositroy;

import com.hospital.database_Api.enums.Specialization;
import com.hospital.database_Api.models.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DoctorRepositroy extends JpaRepository<Doctor,Integer> {

    List<Doctor> findBySpecialization(Specialization specialization);
}
