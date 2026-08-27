package com.example.ApiClima.service;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class ClimaService {

    private static final String BASE_URL =
        "https://api.open-meteo.com/v1/forecast?latitude=%s&longitude=%s&daily=temperature_2m_max,temperature_2m_min,wind_speed_10m_max,wind_gusts_10m_max&current=temperature_2m,wind_speed_10m,wind_direction_10m,relative_humidity_2m&timezone=auto&forecast_days=1";

    private final RestTemplate restTemplate;

    public ClimaService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    private String consultarURL(String apiUrl) {
        String dados;
        ResponseEntity<String> responseEntity = restTemplate.getForEntity(apiUrl, String.class);
        if (responseEntity.getStatusCode().is2xxSuccessful()) {
            dados = responseEntity.getBody();
        } else {
            dados = "falha ao obter dados. codigo de resposta: " + responseEntity.getStatusCode();
        }
        return dados;
    }

    public String consultarClimaBeloHorizonte() {
        String apiUrl = String.format(BASE_URL, "-19.9167", "-43.9345");
        return consultarURL(apiUrl);
    }
}