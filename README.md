# Explicador de Erros

API desenvolvida em Java com Spring Boot, com o objetivo de ajudar programadores a compreender mensagens de erro, identificar possíveis causas e encontrar caminhos para solucionar problemas.

## Objetivo

Criar uma ferramenta que receba mensagens de erro e apresente explicações claras, possíveis causas e orientações de depuração.

## Tecnologias

- Java 22
- Spring Boot
- Spring Web
- Maven
- Git e GitHub

## Funcionalidades

- [x] Estrutura inicial da aplicação Spring Boot
- [x] Endpoint de verificação de status da API
- [x] DTO para recebimento de dados de erro
- [ ] Endpoint para análise de erros
- [ ] Base de conhecimento de erros
- [ ] Integração com LLM local (Ollama)

## Estrutura do projeto

```text
explicador-erros/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── br/com/serz/explicador_erros/
│   │   │       ├── dto/
│   │   │       │   └── ErroRequest.java
│   │   │       ├── StatusController.java
│   │   │       └── ExplicadorErrosApplication.java
│   │   └── resources/
│   │       └── application.properties
│   └── test/
├── pom.xml
└── README.md
```

## Como executar

Clone o repositório:

```bash
git clone https://github.com/SergioAntoniodev/explicador-erros.git
```

Entre na pasta:

```bash
cd explicador-erros
```

Execute a aplicação:

```bash
./mvnw spring-boot:run
```

No Windows PowerShell:

```powershell
.\mvnw.cmd spring-boot:run
```

## Teste da API

Com a aplicação em execução, acesse:

```text
http://localhost:8080/api/status
```

Resposta esperada:

```text
Api funcionando
```

## Status do projeto

Em desenvolvimento.

Este projeto faz parte da minha jornada de aprendizado em Java e desenvolvimento Backend.

---

Desenvolvido por [SergioAntoniodev](https://github.com/SergioAntoniodev).
