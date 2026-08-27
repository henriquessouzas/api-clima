# API REST de Clima - Belo Horizonte

API REST desenvolvida com Spring Boot que consulta e exibe informações meteorológicas
da cidade de Belo Horizonte - MG, utilizando a API pública Open-Meteo.

## Sobre a API utilizada

Este projeto consome a [Open-Meteo](https://open-meteo.com/), uma API gratuita de previsão do
tempo que **não exige criação de conta nem API Key** para o uso implementado aqui.

## Tecnologias

- Java 25
- Spring Boot
- Spring Web (RestTemplate)
- Maven

## Estrutura do projeto

src/ 
└── main/ 
└── java/ 
└── com/example/Atividade_1/ 
├── Atividade1Application.java # classe principal + bean do RestTemplate 
├── controller/ │
└── Controller.java # camada REST 
└── service/ 
└── ClimaService.java # lógica de consumo da API externa


## Endpoint disponível

### GET /clima

Retorna as informações climáticas atuais de Belo Horizonte - MG.

**Exemplo de requisição:**

GET http://localhost:8080/clima

**Resposta Esperada:** JSON com dados fornecidos pela Open-Meteo, incluindo temperatura atual, umidade,
velocidade e direção do vento, e temperaturas máxima/mínima do dia.

## Como executar localmente

### Pré-requisitos
- JDK 25 instalado
- Maven (ou usar o `mvnw` incluso no projeto)

### Passos

1. Clone o repositório:

git clone (https://github.com/yuracandaluz/Atividade_1_DIAW.git)


2. Entre na pasta do projeto:

cd Atividade_1


3. Execute a aplicação:

./mvnw spring-boot:run

(no Windows, use `mvnw.cmd spring-boot:run`)

4. A aplicação estará disponível em `http://localhost:8080`

5. Acesse o endpoint no navegador ou em uma ferramenta como Postman/Insomnia:

http://localhost:8080/clima


## Configuração de API Key

Não é necessária. A Open-Meteo permite consultas gratuitas sem autenticação para os dados
utilizados neste projeto.

## Tratamento de erros

Em caso de falha na comunicação com a API externa (indisponibilidade, timeout, problemas de
rede), a aplicação captura a exceção e retorna uma mensagem de erro indicando a falha na
consulta.

## Dependências principais (pom.xml)

- `spring-boot-starter` - núcleo do Spring Boot
- `spring-boot-starter-web` - suporte a REST Controllers e RestTemplate
- `spring-boot-starter-test` - testes (escopo test)

## Integrantes

- Henrique Souza
- Yurajyanay C. Andaluz
