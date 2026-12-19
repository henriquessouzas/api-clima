# API Clima

![Java](https://img.shields.io/badge/Java-25-ED8B00?logo=openjdk&logoColor=white)
![Spring Boot](https://img.shields.io/badge/Spring_Boot-4.1-6DB33F?logo=springboot&logoColor=white)

API REST que consulta o clima atual de Belo Horizonte na [Open-Meteo](https://open-meteo.com/), sem precisar de conta nem chave de API.

![Resposta da rota /climaBH](docs/telas/clima.png)

## Como rodar

Requer JDK 25.

```bash
git clone https://github.com/henriquessouzas/api-clima.git
cd api-clima
./mvnw spring-boot:run
```

No Windows, use `mvnw.cmd spring-boot:run`.

## Endpoints

| Método | Rota | Descrição |
|---|---|---|
| GET | `/climaBH` | Clima de Belo Horizonte |
| GET | `/clima/{cidade}` | Reservada para outras cidades; hoje sempre devolve Belo Horizonte |

```bash
curl http://localhost:8080/climaBH
```

A resposta é o JSON da Open-Meteo, com temperatura, umidade, velocidade e direção do vento, e as máximas e mínimas do dia.

## Estrutura

- `controller/`: rotas REST
- `service/`: consulta à Open-Meteo com `RestTemplate`

## Autores

Henrique Souza e Yurajyanay C. Andaluz, em atividade da PUC Minas.
