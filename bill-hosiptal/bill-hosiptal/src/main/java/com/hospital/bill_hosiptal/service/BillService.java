package com.hospital.bill_hosiptal.service;

import com.hospital.bill_hosiptal.connecter.BillConnecter;
import com.hospital.bill_hosiptal.convertor.BillConvertor;
import com.hospital.bill_hosiptal.model.Bill;
import com.hospital.bill_hosiptal.requestdto.BillRequestDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class BillService {

    BillConvertor billConvertor;
    BillConnecter billConnecter;
    @Autowired
    public BillService(BillConvertor billConvertor,BillConnecter billConnecter){
        this.billConvertor=billConvertor;
        this.billConnecter=billConnecter;
    }

    public Bill SaveBill(BillRequestDto billRequestDto){
        Bill bill=billConvertor.convertBillToBillRequestDto(billRequestDto);
        Bill bill1=billConnecter.callBillSavingEndPoint(bill);
        return bill1;
    }

    public Bill FindBillById(int id){
        Bill bill=billConnecter.CallBillByIdEndPoint(id);
        return bill;
    }

    public Bill UpdateById(int id,BillRequestDto billRequestDto){
        Bill bill=billConnecter.CallBillUpdateEndPoint(id,billRequestDto);
        return bill;
    }

    public Bill DeleteBillByid(int id){
        Bill bill=billConnecter.CallDeleteBillByIdEndPoint(id);
        return bill;
    }
}
