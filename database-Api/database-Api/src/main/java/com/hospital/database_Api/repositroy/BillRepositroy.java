package com.hospital.database_Api.repositroy;

import com.hospital.database_Api.models.Bill;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BillRepositroy extends JpaRepository<Bill,Integer> {
}
