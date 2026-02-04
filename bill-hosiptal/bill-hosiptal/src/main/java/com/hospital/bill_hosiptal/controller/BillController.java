package com.hospital.bill_hosiptal.controller;

import com.hospital.bill_hosiptal.model.Bill;
import com.hospital.bill_hosiptal.requestdto.BillRequestDto;
import com.hospital.bill_hosiptal.service.BillService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("db/api/bill")
public class BillController {

    BillService billService;
    private BillRequestDto BillRequestDto;

    @Autowired
    public BillController(BillService billService){
        this.billService=billService;
    }

    @RequestMapping("/save")
    public Bill SaveBill(@RequestBody BillRequestDto billRequestDto){
        Bill bill=billService.SaveBill(billRequestDto);
        return bill;
    }

    @GetMapping("find/{id}")
    public Bill findBillById(@PathVariable int id){
        Bill bill=billService.FindBillById(id);
        return bill;
    }

    @PutMapping("/update/{id}")
    public Bill UpdateBill(@PathVariable int id,@RequestBody BillRequestDto billRequestDto){
        Bill bill=billService.UpdateById(id,billRequestDto);
        return bill;
    }

    @DeleteMapping("/delete/{id}")
    public Bill DeleteBill(@PathVariable int id){
        Bill bill=billService.DeleteBillByid(id);
        return bill;
    }
}
