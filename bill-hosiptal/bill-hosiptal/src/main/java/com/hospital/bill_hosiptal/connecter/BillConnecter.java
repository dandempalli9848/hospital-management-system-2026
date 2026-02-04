package com.hospital.bill_hosiptal.connecter;

import com.hospital.bill_hosiptal.model.Bill;
import com.hospital.bill_hosiptal.requestdto.BillRequestDto;
import org.springframework.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.client.RestTemplate;

@Component
public class BillConnecter {

    String Dtabaseurl = "http://localhost:7013/db/api";

    public Bill callBillSavingEndPoint(Bill bill) {
        String url = Dtabaseurl + "/bill/save";

        RequestEntity request = RequestEntity.post(url).body(bill);
        RestTemplate restTemplate = new RestTemplate();
        ResponseEntity<Bill> response = restTemplate.exchange(url, HttpMethod.POST, request, Bill.class);
        return response.getBody();
    }

    public Bill CallBillByIdEndPoint(int id) {
        String url = Dtabaseurl+"/bill/find/{id}";
        RequestEntity request = RequestEntity.get(url).build();
        RestTemplate restTemplate = new RestTemplate();
        ResponseEntity<Bill> response = restTemplate.getForEntity(url, Bill.class, id);
        return response.getBody();
    }

    public Bill CallBillUpdateEndPoint(int id, BillRequestDto bill) {
        String url = Dtabaseurl+"/bill/update/{id}";
        RequestEntity request=RequestEntity.put(url).body(bill);
        RestTemplate restTemplate = new RestTemplate();
        ResponseEntity<Bill> response = restTemplate.exchange(url, HttpMethod.PUT,request, Bill.class, id);
        return response.getBody();
    }

    public Bill CallDeleteBillByIdEndPoint(int id) {
        String url=Dtabaseurl+"/bill/delete/{id}";
        RequestEntity request=RequestEntity.delete(url).build();
        RestTemplate restTemplate=new RestTemplate();
        ResponseEntity<Bill> response=restTemplate.exchange(url,HttpMethod.DELETE,request,Bill.class,id);
        return response.getBody();
    }


}