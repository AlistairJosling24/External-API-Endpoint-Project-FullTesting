package com.example.comp2005.client.Api;


import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class client {

    private final String BASE_URL = "https://web.socem.plymouth.ac.uk/COMP2005/api/";
    private final RestTemplate restTemplate = new RestTemplate();

    public String getData(String endpoint) {
        return restTemplate.getForObject(BASE_URL + endpoint, String.class);
    }
}