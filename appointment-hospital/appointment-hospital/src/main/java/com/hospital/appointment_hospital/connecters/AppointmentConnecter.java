package com.hospital.appointment_hospital.connecters;

import com.hospital.appointment_hospital.RequestDto.AppointmentRequestDto;
import com.hospital.appointment_hospital.model.Appointment;
import org.springframework.http.HttpMethod;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class AppointmentConnecter {

    String DatabaseUrl="http://localhost:7013/db/api";

    public Appointment CallAppiontmentSaveEndPoint(AppointmentRequestDto appointmentRequestDto){
        String url=DatabaseUrl+"/appointment/save";
        RequestEntity request=RequestEntity.post(url).body(appointmentRequestDto);
        RestTemplate restTemplate=new RestTemplate();
        ResponseEntity<Appointment> response=restTemplate.exchange(url, HttpMethod.POST,request,Appointment.class);
        return response.getBody();
    }

    public  Appointment CallFindAppointmentByIdEndPoint(int id){
        String url=DatabaseUrl+"/appointment/find/{id}";
        RequestEntity request=RequestEntity.get(url).build();
        RestTemplate restTemplate=new RestTemplate();
        ResponseEntity<Appointment> response=restTemplate.getForEntity(url,Appointment.class,id);
        return response.getBody();
    }

    public Appointment CallUpdateAppointmentEndPoint(int id, AppointmentRequestDto appointment){
        String url=DatabaseUrl+"/appointment/update/{id}";
        RequestEntity request=RequestEntity.put(url).body(appointment);
        RestTemplate restTemplate=new RestTemplate();
        ResponseEntity<Appointment> response=restTemplate.exchange(url,HttpMethod.PUT,request,Appointment.class,id);
        return response.getBody();
    }

    public Appointment CallDeleteAppointmentByIdEndPoint(int id){
        String url=DatabaseUrl+"/appointment/delete/{id}";
        RequestEntity request=RequestEntity.delete(url).build();
        RestTemplate restTemplate=new RestTemplate();
        ResponseEntity<Appointment> response=restTemplate.exchange(url,HttpMethod.DELETE,request,Appointment.class,id);
        return response.getBody();
    }
}
