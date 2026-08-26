package com.example.ApiClima.contreller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

/**
 Requisitos técnicos
A aplicação deverá:

☕ Utilizar Java e Spring Boot.
🌐 Implementar uma API REST.
🔗 Consumir uma API externa de previsão do tempo.
📍 Consultar os dados referentes a Belo Horizonte - MG.
📦 Processar a resposta recebida da API externa.
📤 Disponibilizar os dados por meio de um endpoint próprio.
🔑 Configurar a API Key, quando necessária, de forma adequada.
🧩 Organizar o projeto seguindo uma estrutura adequada de aplicação Spring Boot.
⚠️ Implementar tratamento básico de erros para situações como falha na comunicação com a API externa ou dados indisponíveis.
🚀 Endpoint esperado
A aplicação deverá disponibilizar pelo menos um endpoint responsável por retornar as informações climáticas de Belo Horizonte.

Por exemplo:

GET /clima  
GET /clima/belo-horizonte
A resposta deverá ser apresentada em JSON, contendo as principais informações meteorológicas obtidas pela API externa.
Informações do clima

-----------------------------------------------------------------------------------------------------

A API deverá ser capaz de obter, sempre que disponibilizadas pelo serviço escolhido, informações como:

🌡️ Temperatura atual
💧 Umidade do ar
💨 Velocidade do vento
🧭 Direção do vento
🌡️ Temperatura máxima e mínima
☁️ Descrição das condições do tempo
📍 Localização da cidade
🕐 Data e horário da consulta
 */


@RestController
public class Controleer {

    @GetMapping("/clima/{cidade}")
    public String getClima(@PathVariable String cidade) {
        return "Informações climáticas para a cidade: " + cidade;
    }

    @GetMapping("/climaBH")
    public String getClimaDefault() {
        return getClima("belo-horizonte");
    }

}