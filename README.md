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
  <img src="https://img.shields.io/badge/Java_26-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java 26" />
  <img src="https://img.shields.io/badge/JUnit_5-25A162?style=for-the-badge&logo=junit5&logoColor=white" alt="JUnit 5" />
  <img src="https://img.shields.io/badge/JaCoCo-EF7C00?style=for-the-badge&logo=codecov&logoColor=white" alt="JaCoCo" />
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
├── event/                              # Módulo do gerenciamento dos eventos
│   ├── debate/                         # Módulo do gerenciamento dos debates, um tipo de evento
│   ├── artistic/                       # Módulo do gerenciamento dos eventos artísticos, um tipo de evento
│   ├── social/                         # Módulo do gerenciamento dos eventos sociais, um tipo de evento
│   ├── competition/                    # Módulo do gerenciamento das competições, um tipo de evento
│   │   └── ranking/                    # Módulo do gerenciamento dos rankings dos competidores nos eventos
│   ├── academico/                      # Módulo do gerenciamento dos eventos academicos
│   ├── extensao/                       # Módulo do gerenciamento dos eventos de extensão
│   └── composto/                       # Módulo do gerenciamento dos eventos compostos
├── publication/                        # Módulo para gerenciamento das publicações dentro do sistema
│   ├── article/                        # Módulo para gerenciamento das Publicações do tipo: Artigos
│   ├── photo/                          # Módulo para gerenciamento das Publicações do tipo: Fotografias
│   ├── ata/                            # Módulo para gerenciamento das Publicações do tipo: Reuniões / Atas
│   ├── 
│   ├── blog/                           # Módulo para gerenciamento das Publicações do tipo: Blog
│   │   └── comentario/                 # Módulo para gerenciamento dos comentários em postagens no Blog
│   └── report/                         # Módulo para gerenciamento das Publicações do tipo: Relatórios
├── enrollment/                         # Módulo de gerenciamento de inscrições em eventos
├── agenda/                             # Módulo de gerenciamento de agendas 
│   └── reserve/                        # Módulo de gerenciamento de Reservas de horários ou espaços na agenda
├── timeline/                           # Módulo de gerenciamento das linhas do tempo
│   └── history/                        # Módulo de gerenciamento das histórias pertencentes as linhas do tempo
├── complaint/                          # Módulo de gerenciamento de denúncias anônimas
└── palette/                            # Módulo de gerenciamento das paletas de design
    └── color/                          # Módulo de gerenciamento de cores isoladas ou pertencentes a paletas
```
