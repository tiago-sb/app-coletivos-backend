<div align="center">
  
<h1> Aplicação Coletivos (Backend)</h1>
Repositório dos Coletivos! Este projeto é um sistema de gerenciamento abrangente voltado para a administração de coletivos, grupos estudantis e organizações independentes. Ele oferece uma infraestrutura robusta para gerenciar membros, eventos, publicações, finanças e reservas de agenda, centralizando toda a operação da organização em uma única API.
Sendo estruturado como uma API RESTful completa, o sistema atende desde o controle de permissões e papéis (Role-Based Access Control) até o gerenciamento de linha do tempo histórica e denúncias.
</div>

---

<div align="center">
<b style="margin-bottom: 20px;">Tecnologias Utilizadas</b>
<br/>
</div>
<br/>
<div align="center">
  <img src="https://img.shields.io/badge/Java_26-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java 26" />
  <img src="https://img.shields.io/badge/Spring_Boot_4.1.1-6DB33F?style=for-the-badge&logo=spring-boot&logoColor=white" alt="Spring Boot 4.1.1" />
  <img src="https://img.shields.io/badge/Spring_Security_7+-6DB33F?style=for-the-badge&logo=spring-security&logoColor=white" alt="Spring Security" />
  <img src="https://img.shields.io/badge/PostgreSQL_17-316192?style=for-the-badge&logo=postgresql&logoColor=white" alt="PostgreSQL 17" />
  <img src="https://img.shields.io/badge/Docker_27+-2496ED?style=for-the-badge&logo=docker&logoColor=white" alt="Docker 27+" />
  <img src="https://img.shields.io/badge/Flyway_11-CC0200?style=for-the-badge&logo=flyway&logoColor=white" alt="Flyway 11" />
  <img src="https://img.shields.io/badge/Maven_3.9+-C71A36?style=for-the-badge&logo=apache-maven&logoColor=white" alt="Maven 3.9+" />
  <img src="https://img.shields.io/badge/OpenAPI_3.1.0-85EA2D?style=for-the-badge&logo=swagger&logoColor=black" alt="Swagger OpenAPI 3.1.0" />
  <img src="https://img.shields.io/badge/JWT_0.13.0-000000?style=for-the-badge&logo=JSON%20web%20tokens&logoColor=white" alt="JWT 0.13.0" />
</div>

---
<div align="center">
<b style="margin-bottom: 20px;">Estrutura do Projeto</b>

</div>
<br/>

```
src/main/java/br/com/coletivos/
│
├── core/                               # Núcleo e configurações transversais
│   ├── config/                         # CorsConfig, SecurityConfig, 
│   ├── security/                       # JwtAuthenticationFilter, jwtService
│   └── exception/                      # GlobalExceptionHandler e exceções 
├── auth/                               # Módulo de autenticação
├── member/                             # Módulo de membros (/api/membros)
├── hello/                              # Módulo com apenas um hello world
├── paper/                              # Módulo de papeis de membros
├── permission/                         # Módulo de permissões de papeis de membros
├── collective/                         # Módulo do gerenciamento da entidade coletivo
├── group/                              # Módulo do gerenciamento dos grupos dentro de coletivos
```
