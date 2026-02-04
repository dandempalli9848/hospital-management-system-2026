package com.hospital.bill_hosiptal.model;

import com.hospital.bill_hosiptal.enums.PaymentStatus;
import com.hospital.bill_hosiptal.requestdto.BillRequestDto;
import lombok.Data;

@Data
public class Bill{

    private Long amount;
    private PaymentStatus paymentStatus;
    private int patientid;

}
