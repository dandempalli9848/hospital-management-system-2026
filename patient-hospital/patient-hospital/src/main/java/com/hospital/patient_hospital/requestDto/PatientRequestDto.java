package com.hospital.patient_hospital.requestDto;

import lombok.Data;
import org.springframework.stereotype.Component;

@Data
public class PatientRequestDto {

    private String name;
    private int age;
    private String gender;
    private String phone;
    private String address;
}
