package com.hospital.database_Api.repositroy;

import com.hospital.database_Api.models.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PatinetRepositroy extends JpaRepository<Patient,Integer> {
}
