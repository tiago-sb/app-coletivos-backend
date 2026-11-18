package br.com.coletivos.system;

import br.com.coletivos.auth.dto.LoginRequestDto;
import br.com.coletivos.common.model.StatusAtivoInativo;
import br.com.coletivos.common.model.StatusExecucao;
import br.com.coletivos.common.model.VisibilidadePublico;
import br.com.coletivos.event.dto.CriarDebateDto;
import br.com.coletivos.event.dto.EventoCompostoRequestDTO;
import br.com.coletivos.event.dto.SubeventoItemDTO;
import br.com.coletivos.member.model.Membro;
import br.com.coletivos.member.repository.MembroRepository;

import com.fasterxml.jackson.databind.ObjectMapper;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@AutoConfigureMockMvc
@ActiveProfiles("test")
class EventosInscricoesSystemTest extends BaseSystemTest {

  @Autowired
  private MockMvc mockMvc;

  @Autowired
  private ObjectMapper objectMapper;

  @Autowired
  private MembroRepository membroRepository;

  @Autowired
  private PasswordEncoder passwordEncoder;

  private UUID membroId;
  private String bearerToken;

  @BeforeEach
  void configurarAmbienteEAutenticar() throws Exception {
    Membro membro = new Membro();
    membro.setMembroId(UUID.randomUUID());
    membro.setNome("Usuário teste");
    membro.setMatricula("111111111");
    membro.setCpf("11111111111");
    membro.setEmail("usuario.teste@gmail.com");
    membro.setSenha(passwordEncoder.encode("senha_teste_usuario"));
    membro.setStatusAtivoInativo(StatusAtivoInativo.ATIVO);

    Membro membroSalvo = membroRepository.save(membro);
    this.membroId = membroSalvo.getMembroId();

    MvcResult loginResult = mockMvc.perform(post("/api/auth/login")
        .contentType(MediaType.APPLICATION_JSON)
        .content(objectMapper.writeValueAsString(
          new LoginRequestDto("usuario.teste@gmail.com", "senha_teste_usuario")
        )))
      .andExpect(status().isOk())
      .andReturn();

    String accessToken = objectMapper.readTree(loginResult.getResponse().getContentAsString())
      .get("accessToken").asText();
    this.bearerToken = "Bearer " + accessToken;
  }

  @Test
  @DisplayName("TS05 - Criação de evento composto e inscrição")
  void deveCriarEventoCompostoComSubeventosERegistrarInscricao() throws Exception {
    // Parte 01: Criar dois subeventos concretos do tipo Debate (/api/eventos/debates)
    LocalDate dataEvento = LocalDate.of(2026, 12, 15);

    CriarDebateDto debate1Dto = new CriarDebateDto(
      "Engenharia de Software Moderna",
      "Discussão sobre arquiteturas modulares e testes",
      "Auditório Módulo Luísão - UESB",
      dataEvento,
      dataEvento,
      LocalTime.of(9, 0),
      LocalTime.of(10, 30),
      null,
      100,
      VisibilidadePublico.EXTERNO,
      StatusExecucao.AGENDADO,
      null,
      null,
      null,
      null,
      List.of()
    );

    MvcResult debate1Result = mockMvc.perform(post("/api/eventos/debates")
        .header(HttpHeaders.AUTHORIZATION, bearerToken)
        .contentType(MediaType.APPLICATION_JSON)
        .content(objectMapper.writeValueAsString(debate1Dto)))
      .andExpect(status().isCreated())
      .andReturn();

    UUID debate1Id = UUID.fromString(
      objectMapper.readTree(debate1Result.getResponse().getContentAsString()).get("id").asText()
    );

    CriarDebateDto debate2Dto = new CriarDebateDto(
      "Robótica Educacional e IoT",
      "Apresentação de protótipos com ESP32",
      "Auditório Módulo Luísão - UESB",
      dataEvento,
      dataEvento,
      LocalTime.of(10, 45),
      LocalTime.of(12, 0),
      null,
      100,
      VisibilidadePublico.EXTERNO,
      StatusExecucao.AGENDADO,
      null,
      null,
      null,
      null,
      List.of()
    );

    MvcResult debate2Result = mockMvc.perform(post("/api/eventos/debates")
        .header(HttpHeaders.AUTHORIZATION, bearerToken)
        .contentType(MediaType.APPLICATION_JSON)
        .content(objectMapper.writeValueAsString(debate2Dto)))
      .andExpect(status().isCreated())
      .andReturn();

    UUID debate2Id = UUID.fromString(
      objectMapper.readTree(debate2Result.getResponse().getContentAsString()).get("id").asText()
    );

    // Parte 02: Criar Evento Composto vinculando os subeventos (/api/eventos/compostos)
    EventoCompostoRequestDTO eventoCompostoDto = new EventoCompostoRequestDTO(
      "I Simpósio de Computação da UESB",
      "Evento anual integrado com mesas de debate e oficinas",
      "Campus Vitória da Conquista",
      dataEvento,
      dataEvento,
      LocalTime.of(8, 30),
      LocalTime.of(18, 0),
      "coletivos.uesb.br/simposio-2026",
      200,
      VisibilidadePublico.EXTERNO,
      StatusExecucao.AGENDADO,
      null,
      null,
      null,
      null,
      true,
      List.of(
        new SubeventoItemDTO(debate1Id, 1),
        new SubeventoItemDTO(debate2Id, 2)
      )
    );

    MvcResult eventoResult = mockMvc.perform(post("/api/eventos/compostos")
        .header(HttpHeaders.AUTHORIZATION, bearerToken)
        .contentType(MediaType.APPLICATION_JSON)
        .content(objectMapper.writeValueAsString(eventoCompostoDto)))
      .andExpect(status().isCreated())
      .andExpect(jsonPath("$.nome").value("I Simpósio de Computação da UESB"))
      .andExpect(jsonPath("$.subeventos.length()").value(2))
      .andReturn();

    UUID eventoCompostoId = UUID.fromString(
      objectMapper.readTree(eventoResult.getResponse().getContentAsString()).get("id").asText()
    );

    // Parte 03: Realizar inscrição do membro no Evento Composto (POST /api/inscricoes)
    Map<String, Object> inscricaoPayload = new HashMap<>();
    inscricaoPayload.put("eventoId", eventoCompostoId);
    inscricaoPayload.put("membroId", membroId);

    mockMvc.perform(post("/api/enrollment/membros/{membroId}", membroId)
        .header(HttpHeaders.AUTHORIZATION, bearerToken)
        .contentType(MediaType.APPLICATION_JSON)
        .content(objectMapper.writeValueAsString(inscricaoPayload)))
      .andExpect(status().isCreated());

    // Parte 04: Consultar o Evento Composto e o registro da inscrição
    mockMvc.perform(get("/api/eventos/compostos/{id}", eventoCompostoId)
        .header(HttpHeaders.AUTHORIZATION, bearerToken)
        .accept(MediaType.APPLICATION_JSON))
      .andExpect(status().isOk())
      .andExpect(jsonPath("$.id").value(eventoCompostoId.toString()))
      .andExpect(jsonPath("$.subeventos.length()").value(2))
      .andExpect(jsonPath("$.subeventos[0].ordem").value(1))
      .andExpect(jsonPath("$.subeventos[1].ordem").value(2));

    mockMvc.perform(get("/api/enrollment/eventos/{eventoId}", eventoCompostoId)
        .header(HttpHeaders.AUTHORIZATION, bearerToken)
        .accept(MediaType.APPLICATION_JSON))
      .andExpect(status().isOk())
      .andExpect(jsonPath("$.length()").value(1)); 
  }
}