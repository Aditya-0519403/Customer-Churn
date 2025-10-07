package com.example.service;

import com.example.user.UserRecord;

import org.springframework.web.client.RestTemplate;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpEntity;
import org.springframework.http.MediaType;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Component;
import org.springframework.core.ParameterizedTypeReference;


@Component
public class PythonServiceClient {
    
    String url="http://localhost:5000/get-list";

    RestTemplate restTemplate=new RestTemplate();
    
    public List<UserRecord> getService(List<UserRecord> list,List<UserRecord> list0) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);

        Map<String, List<UserRecord>> requestBody = new HashMap<>();
        requestBody.put("list1", list);
        requestBody.put("list2", list0);

        HttpEntity <Map<String,List<UserRecord>>> request = new HttpEntity<>(requestBody, headers);
        ResponseEntity<List<UserRecord>> response = restTemplate.exchange(url,HttpMethod.POST,request,new ParameterizedTypeReference<List<UserRecord>>() {});
        List<UserRecord> responseMaps = response.getBody();
        return responseMaps;
    }
}