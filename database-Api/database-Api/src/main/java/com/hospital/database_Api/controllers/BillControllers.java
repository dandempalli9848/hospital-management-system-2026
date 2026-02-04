package com.hospital.database_Api.controllers;

import com.hospital.database_Api.models.Bill;
import com.hospital.database_Api.repositroy.BillRepositroy;
import com.hospital.database_Api.repositroy.PatinetRepositroy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/db/api/bill")
public class BillControllers {

    BillRepositroy billRepositroy;

    
    @Autowired
    public BillControllers(BillRepositroy billRepositroy, PatinetRepositroy patinetRepositroy){
        this.billRepositroy=billRepositroy;

    }

    @PostMapping("/save")
    public Bill SaveBill(@RequestBody Bill bill){
      return billRepositroy.save(bill);

    }

    @GetMapping("/find/{id}")
    public Bill FindBillById(@PathVariable int id){
        return billRepositroy.findById(id).orElse(null);
    }

    @PutMapping("/update/{id}")
    public Bill UpdateBill(@PathVariable int id,@RequestBody Bill bill){
        Bill exsistingBill=billRepositroy.findById(id).orElse(null);
        exsistingBill.setAmount(bill.getAmount());
        exsistingBill.setPatientid(bill.getPatientid());
        exsistingBill.setPaymentStatus(bill.getPaymentStatus());
        return billRepositroy.save(exsistingBill);
    }

    @DeleteMapping("/delete/{id}")
    public void Delete(@PathVariable int id){
        billRepositroy.deleteById(id);
        return;
    }
}
