package com.hospital.bill_hosiptal.convertor;

import com.hospital.bill_hosiptal.model.Bill;
import com.hospital.bill_hosiptal.requestdto.BillRequestDto;
import org.springframework.stereotype.Component;

@Component
public class BillConvertor {

    public Bill convertBillToBillRequestDto(BillRequestDto billRequestDto){
        Bill bill=new Bill();

        bill.setAmount(billRequestDto.getAmount());
        bill.setPaymentStatus(billRequestDto.getPaymentStatus());
        bill.setPatientid(billRequestDto.getPatientid());
        return bill;
    }
}
