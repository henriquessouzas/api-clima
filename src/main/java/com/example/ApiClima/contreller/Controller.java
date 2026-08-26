package com.example.ApiClima.contreller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class Controller {

    @GetMapping("/clima/{cidade}")
    public String getClima(@PathVariable String cidade) {
        return "Informações climáticas para a cidade: " + cidade;
    }

    @GetMapping("/climaBH")
    public String getClimaDefault() {
        return getClima("belo-horizonte");
    }

}