package com.hospital.patient_hospital.converters;
import com.hospital.patient_hospital.model.Patient;
import com.hospital.patient_hospital.requestDto.PatientRequestDto;
import org.springframework.stereotype.Component;

@Component
public class PatientConverter {

    public Patient convertPatientToPatientRequestDto(PatientRequestDto patientRequestDto){

        Patient patient=new Patient();

        patient.setName(patientRequestDto.getName());
        patient.setAge(patientRequestDto.getAge());
        patient.setGender(patientRequestDto.getGender());
        patient.setPhone(patientRequestDto.getPhone());
        patient.setAddress(patientRequestDto.getAddress());
        return patient;
    }
}
