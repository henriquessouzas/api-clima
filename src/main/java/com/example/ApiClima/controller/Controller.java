package com.example.ApiClima.controller;

import com.example.ApiClima.service.ClimaService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {

    private final ClimaService climaService;

    public Controller(ClimaService climaService) {
        this.climaService = climaService;
    }

    @GetMapping("/clima/{cidade}")
    public String getClima(@PathVariable String cidade) {
        return climaService.consultarClimaBeloHorizonte();
    }

    @GetMapping("/climaBH")
    public String getClimaDefault() {
        return getClima("belo-horizonte");
    }
}