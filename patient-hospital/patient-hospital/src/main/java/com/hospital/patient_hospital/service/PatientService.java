package com.hospital.patient_hospital.service;

import com.hospital.patient_hospital.connectors.PatientConnector;
import com.hospital.patient_hospital.converters.PatientConverter;
import com.hospital.patient_hospital.model.Patient;
import com.hospital.patient_hospital.requestDto.PatientRequestDto;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.convert.PeriodUnit;
import org.springframework.stereotype.Service;

@Service

public class PatientService {


    PatientConverter patientConverter;
    PatientConnector patientConnector;
    @Autowired
    public PatientService(PatientConverter patientConverter, PatientConnector patientConnector){
        this.patientConverter=patientConverter;
        this.patientConnector=patientConnector;
    }

    public Patient SavePatient(PatientRequestDto patientRequestDto){

        Patient patient=patientConverter.convertPatientToPatientRequestDto(patientRequestDto);

        Patient patient1=patientConnector.CallPatientSaveEndPoint(patient);

        return patient1;
    }

    public Patient findPatientById(int id){
        Patient patient=patientConnector.CallFindPatientByid(id);
        return patient;
    }

    public Patient UpdatePatientById(int id,PatientRequestDto patientRequestDto){
        Patient patient=patientConnector.CallUpdatePatientBYid(id,patientRequestDto);
        return patient;
    }

    public Patient DeletePatientByid(int id){
        Patient patient=patientConnector.DeletePatientByid(id);
        return patient;
    }
}
