# BACKLOG: Aplicação Coletivos

## 1. Configuração e infraestrutura

### 1.1 Projeto

* [X] Configurar projeto Spring Boot
* [X] Configurar Java 26
* [X] Configurar Maven
* [X] Configurar variáveis de ambiente
* [X] Configurar Docker e Docker Compose
* [X] Configurar PostgreSQL
* [X] Configurar conexão com banco de dados

### 1.2 Banco de dados

* [X] Configurar Spring Data JPA
* [X] Configurar Flyway
* [ ] Criar estrutura inicial de migrations
* [ ] Definir estratégia de UUID
* [ ] Criar migration das tabelas
* [ ] Criar índices e constraints
* [ ] Definir chaves estrangeiras
* [ ] Definir constraints de unicidade

### 1.3 API

* [ ] Configurar Spring Web MVC
* [ ] Configurar tratamento global de exceções
* [ ] Configurar validação de dados
* [ ] Configurar Springdoc OpenAPI
* [ ] Documentar endpoints

---

# 2. Identidade e acesso

## 2.1 Membros — `member/`

* [X] Criar entidade `Member`
* [X] Criar repository
* [ ] Criar DTOs
* [X] Criar service
* [X] Criar controller
* [ ] Cadastrar membro
* [ ] Consultar membro
* [ ] Atualizar membro
* [ ] Desativar membro
* [ ] Reativar membro
* [ ] Consultar status do membro
* [ ] Validar CPF único
* [ ] Validar matrícula única
* [ ] Validar e-mail único

## 2.2 Autenticação — `auth/`

* [ ] Configurar Spring Security
* [ ] Criar autenticação por e-mail/matrícula e senha
* [ ] Implementar hash de senha com BCrypt
* [ ] Implementar geração de JWT
* [ ] Implementar validação de JWT
* [ ] Implementar filtro JWT
* [ ] Implementar refresh token
* [ ] Implementar logout/invalidação de sessão
* [ ] Implementar recuperação de senha
* [ ] Implementar alteração de senha
* [ ] Configurar autorização baseada em permissões

## 2.3 Papéis — `group/term/paper/`

* [X] Criar entidade `Paper`
* [X] Criar repository
* [X] Criar service
* [X] Criar controller
* [ ] Criar papel
* [ ] Editar papel
* [ ] Excluir/desativar papel
* [ ] Listar papéis

## 2.4 Permissões — `group/term/permission/`

* [ ] Criar entidade `Permission`
* [ ] Criar repository
* [ ] Criar service
* [ ] Criar controller
* [ ] Criar permissão
* [ ] Associar permissão a papel
* [ ] Remover permissão de papel
* [ ] Consultar permissões de um papel
* [ ] Implementar verificação de autorização

---

# 3. Organização dos coletivos

## 3.1 Coletivos — `collective/`

* [ ] Criar entidade `Collective`
* [ ] Criar repository
* [ ] Criar service
* [ ] Criar controller
* [ ] Criar coletivo
* [ ] Editar coletivo
* [ ] Consultar coletivo
* [ ] Listar coletivos
* [ ] Desativar coletivo
* [ ] Definir período de existência
* [ ] Controlar status do coletivo

## 3.2 Grupos — `group/`

* [ ] Criar entidade `Group`
* [ ] Criar repository
* [ ] Criar service
* [ ] Criar controller
* [ ] Criar grupo dentro de coletivo
* [ ] Editar grupo
* [ ] Consultar grupo
* [ ] Listar grupos de um coletivo
* [ ] Desativar grupo

## 3.3 Afiliação — `affiliation/`

* [ ] Criar entidade `Affiliation`
* [ ] Criar membro em coletivo
* [ ] Remover membro de coletivo
* [ ] Consultar membros de um coletivo
* [ ] Consultar coletivos de um membro
* [ ] Registrar data de entrada
* [ ] Registrar data de saída
* [ ] Controlar status da afiliação

## 3.4 Vínculos — `group/bond/`

* [ ] Criar entidade `Bond`
* [ ] Vincular membro a grupo
* [ ] Remover vínculo
* [ ] Consultar membros de um grupo
* [ ] Consultar grupos de um membro
* [ ] Registrar início do vínculo
* [ ] Registrar fim do vínculo
* [ ] Controlar status do vínculo

## 3.5 Vigência — `group/term/`

* [ ] Criar entidade `Term`
* [ ] Associar papel a vínculo
* [ ] Definir data de início
* [ ] Definir data de término
* [ ] Consultar papel vigente
* [ ] Alterar papel de membro
* [ ] Histórico de papéis
* [ ] Impedir sobreposição de vigências incompatíveis

---

# 4. Eventos

## 4.1 Evento — `event/`

* [ ] Criar entidade `Event`
* [ ] Criar repository
* [ ] Criar service
* [ ] Criar controller
* [ ] Criar evento
* [ ] Editar evento
* [ ] Cancelar evento
* [ ] Consultar evento
* [ ] Listar eventos
* [ ] Filtrar eventos
* [ ] Definir data e horário
* [ ] Definir localização
* [ ] Definir limite de inscrições
* [ ] Definir visibilidade
* [ ] Definir status de execução
* [ ] Associar grupo de origem
* [ ] Associar papel de origem
* [ ] Associar grupo alvo
* [ ] Associar papel alvo

## 4.2 Eventos de coletivos

* [ ] Associar evento a coletivo
* [ ] Associar evento a múltiplos coletivos
* [ ] Listar coletivos participantes
* [ ] Consultar eventos de um coletivo

## 4.3 Debate — `event/debate/`

* [ ] Criar entidade `Debate`
* [ ] Criar debate
* [ ] Cadastrar debatedor membro
* [ ] Cadastrar debatedor externo
* [ ] Listar debatedores

## 4.4 Artístico — `event/artistic/`

* [ ] Criar entidade `Artistic`
* [ ] Criar evento artístico
* [ ] Cadastrar artista
* [ ] Listar artistas

## 4.5 Ação social — `event/social/`

* [ ] Criar entidade `SocialAction`
* [ ] Criar ação social
* [ ] Definir público-alvo
* [ ] Consultar ações sociais

## 4.6 Competição — `event/competition/`

* [ ] Criar entidade `Competition`
* [ ] Criar competição
* [ ] Definir tipo de competição
* [ ] Cadastrar participantes
* [ ] Registrar resultados

## 4.7 Ranking — `event/competition/ranking/`

* [ ] Criar entidade `Ranking`
* [ ] Criar ranking
* [ ] Adicionar participante
* [ ] Registrar pontuação
* [ ] Atualizar posição
* [ ] Consultar ranking
* [ ] Ordenar participantes por pontuação

---

# 5. Inscrições — `enrollment/`

* [ ] Criar entidade `ExternalUser`
* [ ] Criar entidade `Enrollment`
* [ ] Criar inscrição em evento
* [ ] Permitir inscrição de usuário externo
* [ ] Validar dados do inscrito
* [ ] Impedir inscrição duplicada
* [ ] Controlar quantidade máxima de inscrições
* [ ] Cancelar inscrição
* [ ] Consultar inscrição
* [ ] Listar inscritos de um evento
* [ ] Registrar data da inscrição
* [ ] Atualizar contador de inscrições

---

# 6. Publicações

## 6.1 Publicação — `publication/`

* [ ] Criar entidade `Publication`
* [ ] Criar publicação
* [ ] Editar publicação
* [ ] Excluir/desativar publicação
* [ ] Consultar publicação
* [ ] Listar publicações
* [ ] Definir visibilidade
* [ ] Definir status
* [ ] Associar autores
* [ ] Definir função dos autores
* [ ] Associar publicação a coletivo

## 6.2 Artigo — `publication/article/`

* [ ] Criar entidade `Article`
* [ ] Criar artigo
* [ ] Definir resumo
* [ ] Adicionar orientador
* [ ] Consultar orientadores

## 6.3 Imagem — `publication/image/`

* [ ] Criar entidade `PublicationImage`
* [ ] Adicionar imagem
* [ ] Remover imagem
* [ ] Listar imagens da publicação
* [ ] Armazenar URL da imagem

## 6.4 Foto — `publication/photo/`

* [ ] Criar entidade `Photo`
* [ ] Criar foto
* [ ] Definir legenda
* [ ] Definir localização
* [ ] Registrar curtidas

## 6.5 Ata — `publication/meeting/`

* [ ] Criar entidade `Meeting`
* [ ] Registrar ata
* [ ] Registrar data
* [ ] Registrar horário de início
* [ ] Registrar horário de término

## 6.6 Relatório — `publication/report/`

* [ ] Criar entidade `Report`
* [ ] Criar relatório
* [ ] Definir descrição
* [ ] Consultar relatório

---

# 7. Agenda

## 7.1 Agenda — `agenda/`

* [ ] Criar entidade `Agenda`
* [ ] Associar agenda ao coletivo
* [ ] Consultar agenda do coletivo
* [ ] Listar compromissos
* [ ] Filtrar por período

## 7.2 Reservas — `agenda/reserve/`

* [ ] Criar entidade `Reserve`
* [ ] Criar reserva
* [ ] Editar reserva
* [ ] Cancelar reserva
* [ ] Definir período da reserva
* [ ] Associar membro à reserva
* [ ] Associar reserva a evento
* [ ] Impedir conflitos de horário
* [ ] Consultar reservas
* [ ] Controlar status da reserva

---

# 8. Linha do tempo

## 8.1 Linha do tempo — `timeline/`

* [ ] Criar entidade `Timeline`
* [ ] Associar linha do tempo ao coletivo
* [ ] Consultar linha do tempo
* [ ] Listar acontecimentos

## 8.2 História — `timeline/history/`

* [ ] Criar entidade `History`
* [ ] Criar acontecimento histórico
* [ ] Definir nome
* [ ] Definir descrição
* [ ] Definir data
* [ ] Associar escritores
* [ ] Associar personagens
* [ ] Consultar história
* [ ] Editar história
* [ ] Excluir história

---

# 9. Denúncias — `complaint/`

* [ ] Criar entidade `Complaint`
* [ ] Permitir denúncia por usuário externo
* [ ] Criar denúncia
* [ ] Definir título
* [ ] Definir conteúdo
* [ ] Registrar data
* [ ] Criar fluxo de análise
* [ ] Alterar status da denúncia
* [ ] Consultar denúncia
* [ ] Listar denúncias
* [ ] Restringir acesso às denúncias

---

# 10. Financeiro

## 10.1 Fluxo de caixa — `cash_flow/`

* [ ] Criar entidade `CashFlow`
* [ ] Criar fluxo de caixa
* [ ] Associar responsável
* [ ] Definir descrição
* [ ] Calcular valor total
* [ ] Consultar fluxo de caixa
* [ ] Listar movimentações
* [ ] Gerar resumo financeiro

## 10.2 Entradas — `cash_flow/prohibited/`

* [ ] Criar entidade `Entry`
* [ ] Registrar entrada
* [ ] Associar entrada ao evento
* [ ] Associar responsável
* [ ] Registrar valor
* [ ] Registrar descrição
* [ ] Atualizar total do fluxo de caixa

## 10.3 Saídas — `cash_flow/exit/`

* [ ] Criar entidade `Exit`
* [ ] Registrar saída
* [ ] Associar saída ao evento
* [ ] Associar responsável
* [ ] Registrar valor
* [ ] Registrar descrição
* [ ] Atualizar total do fluxo de caixa
* [ ] Impedir saída inválida conforme regras financeiras

---

# 11. Paletas

## 11.1 Paleta — `palette/`

* [ ] Criar entidade `Palette`
* [ ] Criar paleta
* [ ] Editar paleta
* [ ] Excluir paleta
* [ ] Definir visibilidade
* [ ] Associar paleta a membro
* [ ] Listar paletas de um membro

## 11.2 Cores — `palette/color/`

* [ ] Criar entidade `Color`
* [ ] Adicionar cor à paleta
* [ ] Remover cor
* [ ] Editar cor
* [ ] Validar código hexadecimal
* [ ] Listar cores da paleta

---

# 12. Segurança e controle de acesso

* [ ] Definir modelo de autorização
* [ ] Implementar autorização por papel
* [ ] Implementar autorização por permissão
* [ ] Validar acesso ao coletivo
* [ ] Validar acesso ao grupo
* [ ] Validar acesso a recursos privados
* [ ] Configurar CORS
* [ ] Configurar proteção de endpoints
* [ ] Configurar rate limiting com Bucket4j
* [ ] Definir limites por endpoint
* [ ] Criar tratamento para excesso de requisições
* [ ] Registrar eventos relevantes de segurança

---

# 13. Validação e tratamento de erros

* [ ] Criar exceções de domínio
* [ ] Criar `GlobalExceptionHandler`
* [ ] Padronizar respostas de erro
* [ ] Validar DTOs
* [ ] Validar UUIDs
* [ ] Validar datas
* [ ] Validar períodos
* [ ] Validar relacionamentos
* [ ] Validar permissões
* [ ] Validar regras de negócio

---

# 14. Testes

## 14.1 Testes unitários

* [ ] Testar services
* [ ] Testar regras de negócio
* [ ] Testar validações
* [ ] Testar autenticação
* [ ] Testar geração de JWT
* [ ] Testar autorização
* [ ] Testar rate limiting

## 14.2 Testes de integração

* [ ] Testar repositories
* [ ] Testar JPA
* [ ] Testar migrations
* [ ] Testar controllers
* [ ] Testar autenticação
* [ ] Testar endpoints protegidos
* [ ] Testar integração com PostgreSQL

## 14.3 Testes de segurança

* [ ] Testar acesso autenticado
* [ ] Testar acesso não autenticado
* [ ] Testar permissões
* [ ] Testar papéis
* [ ] Testar JWT inválido
* [ ] Testar JWT expirado
* [ ] Testar rate limiting

---

# 15. Documentação

* [ ] Documentar arquitetura
* [ ] Documentar módulos
* [ ] Documentar regras de negócio
* [ ] Documentar autenticação
* [ ] Documentar autorização
* [ ] Documentar endpoints
* [ ] Configurar Swagger
* [ ] Documentar códigos de resposta HTTP
* [ ] Documentar migrations
* [ ] Criar README do projeto
* [ ] Criar documentação para execução local
* [ ] Documentar configuração do Docker

---

# 16. Infraestrutura e produção

* [ ] Criar Dockerfile
* [ ] Criar Docker Compose para desenvolvimento
* [ ] Configurar PostgreSQL no Docker
* [ ] Configurar variáveis de ambiente
* [ ] Separar configurações de desenvolvimento/produção
* [ ] Configurar logs
* [ ] Configurar health check
* [ ] Configurar Actuator
* [ ] Configurar backup do banco
* [ ] Configurar CI/CD
* [ ] Criar pipeline de testes
* [ ] Criar pipeline de build
* [ ] Criar pipeline de deploy

---

# MVP — Prioridade inicial

## Sprint 1 — Fundação

* [ ] Configuração Spring Boot
* [ ] PostgreSQL
* [ ] JPA
* [ ] Flyway
* [ ] Docker
* [ ] Estrutura dos módulos
* [ ] Tratamento global de exceções
* [ ] Validação
* [ ] Swagger

## Sprint 2 — Identidade

* [ ] Member
* [ ] Auth
* [ ] JWT
* [ ] BCrypt
* [ ] Spring Security
* [ ] Papel
* [ ] Permissão
* [ ] Autorização

## Sprint 3 — Coletivos

* [ ] Collective
* [ ] Group
* [ ] Affiliation
* [ ] Bond
* [ ] Term
* [ ] Controle de acesso aos coletivos

## Sprint 4 — Eventos

* [ ] Event
* [ ] Event/Collective
* [ ] Debate
* [ ] Artistic
* [ ] Social Action
* [ ] Competition
* [ ] Ranking
* [ ] Enrollment

## Sprint 5 — Conteúdo

* [ ] Publication
* [ ] Article
* [ ] Image
* [ ] Photo
* [ ] Meeting
* [ ] Report

## Sprint 6 — Organização

* [ ] Agenda
* [ ] Reserve
* [ ] Timeline
* [ ] History

## Sprint 7 — Complementos

* [ ] Complaint
* [ ] Cash Flow
* [ ] Entry
* [ ] Exit
* [ ] Palette
* [ ] Color

## Sprint 8 — Qualidade

* [ ] Testes unitários
* [ ] Testes de integração
* [ ] Testes de segurança
* [ ] Testes de autorização
* [ ] Testes de rate limiting
* [ ] Documentação completa
* [ ] Preparação para produção
