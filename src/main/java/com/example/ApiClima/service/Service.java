package com.example.ApiClima.service;

import org.springframework.http.ResponseEntity;
import org.springframework.web.client.RestTemplate;

public class Service {
    public static final String BASE_URL = "https://api.open-meteo.com/v1/forecast?latitude=LATITUDE&longitude=LONGITUDE&hourly=temperature_2m";


    private String consultarURL(String apiUrl){
        String dados = "";
        RestTemplate restTemplate = new RestTemplate();
        ResponseEntity<String> responseEntity = restTemplate.getForEntity(apiUrl, String.class);
        
        if(responseEntity.getStatusCode().is2xxSuccessful()){
            dados = responseEntity.getBody();
        } else {
            dados = "falha ao obter dados. codigo de resposta: " + responseEntity.getStatusCode();
        }
        return dados;
    }

    public String consultarClimaBeloHorizonte() {
        String apiUrl = BASE_URL.replace("LATITUDE", "-19.9167").replace("LONGITUDE", "-43.9345");
        return consultarURL(apiUrl);
    }
}