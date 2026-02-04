package com.hospital.patient_hospital.connectors;

import com.hospital.patient_hospital.model.Patient;
import com.hospital.patient_hospital.requestDto.PatientRequestDto;
import org.springframework.http.HttpMethod;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class PatientConnector {

    String DatabaseUrl="http://localhost:7013/db/api";

    public Patient CallPatientSaveEndPoint(Patient patient){
        String url=DatabaseUrl+"/patient/save";
        RequestEntity request=RequestEntity.post(url).body(patient);
        RestTemplate restTemplate=new RestTemplate();
      ResponseEntity<Patient> response= restTemplate.exchange(url, HttpMethod.POST ,request,Patient.class);

      return response.getBody();
    }

    public Patient CallFindPatientByid(int id){
        String url=DatabaseUrl+"/patient/find/{id}";
        RequestEntity request=RequestEntity.get(url).build();
        RestTemplate restTemplate=new RestTemplate();
        ResponseEntity<Patient> response=restTemplate.getForEntity(url,Patient.class,id);
        return response.getBody();
    }

    public Patient CallUpdatePatientBYid(int id, PatientRequestDto patient){
        String url=DatabaseUrl+"/patient/update/{id}";
        RequestEntity request=RequestEntity.put(url).body(patient);
        RestTemplate restTemplate=new RestTemplate();
        ResponseEntity<Patient> response=restTemplate.exchange(url,HttpMethod.PUT,request, Patient.class,id);
        return response.getBody();
    }

    public Patient DeletePatientByid(int id){
        String url=DatabaseUrl+"/patient/delete/{id}";
        RequestEntity request=RequestEntity.delete(url).build();
        RestTemplate restTemplate=new RestTemplate();
        ResponseEntity<Patient> response=restTemplate.exchange(url,HttpMethod.DELETE,request,Patient.class,id);
        return response.getBody();
    }
}
