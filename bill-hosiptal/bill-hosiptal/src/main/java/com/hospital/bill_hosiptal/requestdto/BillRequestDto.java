package com.hospital.bill_hosiptal.requestdto;

import com.hospital.bill_hosiptal.enums.PaymentStatus;
import lombok.Data;

@Data
public class BillRequestDto {
    private Long amount;
    private PaymentStatus paymentStatus;
    private int patientid;
}
