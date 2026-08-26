package com.example.ApiClima.contreller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controleer {

    @GetMapping("/clima/{cidade}")
    public String getClima(@PathVariable String cidade) {
        
    }
}