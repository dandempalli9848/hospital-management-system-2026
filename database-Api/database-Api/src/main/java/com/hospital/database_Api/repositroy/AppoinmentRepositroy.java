package com.hospital.database_Api.repositroy;

import com.hospital.database_Api.models.Appointment;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface AppoinmentRepositroy extends JpaRepository<Appointment, Integer> {
}
