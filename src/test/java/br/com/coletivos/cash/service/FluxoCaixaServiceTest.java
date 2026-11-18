package br.com.coletivos.cash.service;

import br.com.coletivos.cash.dto.FluxoCaixaRequestDto;
import br.com.coletivos.cash.dto.FluxoCaixaResponseDto;
import br.com.coletivos.cash.model.FluxoCaixa;
import br.com.coletivos.cash.model.FluxoCaixaComprovante;
import br.com.coletivos.cash.repository.FluxoCaixaComprovanteRepository;
import br.com.coletivos.cash.repository.FluxoCaixaRepository;
import br.com.coletivos.collective.model.Coletivo;
import br.com.coletivos.collective.repository.ColetivoRepository;
import br.com.coletivos.common.model.StatusAtivoInativo;
import br.com.coletivos.common.model.TipoMovimentacao;
import br.com.coletivos.member.model.Membro;
import br.com.coletivos.common.model.CategoriaMovimentacao;
import br.com.coletivos.member.repository.MembroRepository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;
import java.time.LocalDate;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class FluxoCaixaServiceTest {

  @Mock
  private FluxoCaixaRepository fluxoCaixaRepository;

  @Mock
  private FluxoCaixaComprovanteRepository comprovanteRepository;

  @Mock
  private ColetivoRepository coletivoRepository;

  @Mock
  private MembroRepository membroRepository;

  @InjectMocks
  private FluxoCaixaService fluxoCaixaService;

  @Test
  @DisplayName("TU16 - Criar movimentação financeira com sucesso")
  void deveCriarMovimentacaoFinanceiraComSucessoQuandoDadosForemValidos() {
    // valores mockados de forma aleatória
    UUID coletivoId = UUID.randomUUID();
    UUID membroId = UUID.randomUUID();
    UUID fluxoGeradoId = UUID.randomUUID();
    UUID comprovanteGeradoId = UUID.randomUUID();
    LocalDate dataMovimentacao = LocalDate.of(2026, 11, 12);
    BigDecimal valor = new BigDecimal("250.00");

    FluxoCaixaRequestDto dto = new FluxoCaixaRequestDto(
      coletivoId,
      membroId,
      TipoMovimentacao.ENTRADA,
      CategoriaMovimentacao.DOACAO,
      "Doação para evento acadêmico",
      valor,
      dataMovimentacao,
      List.of("coletivos.com/comprovante-1.pdf")
    );

    Coletivo coletivo = new Coletivo();
    coletivo.setId(coletivoId);

    Membro membro = new Membro();
    membro.setMembroId(membroId);
    membro.setNome("Usuário Teste");

    when(coletivoRepository.findById(coletivoId)).thenReturn(Optional.of(coletivo));
    when(membroRepository.findById(membroId)).thenReturn(Optional.of(membro));

    when(fluxoCaixaRepository.save(any(FluxoCaixa.class))).thenAnswer(invocation -> {
      FluxoCaixa fluxo = invocation.getArgument(0);
      fluxo.setId(fluxoGeradoId);
      return fluxo;
    });

    when(comprovanteRepository.saveAll(anyList())).thenAnswer(invocation -> {
      List<FluxoCaixaComprovante> lista = invocation.getArgument(0);
      lista.get(0).setId(comprovanteGeradoId);
      return lista;
    });

    FluxoCaixaResponseDto response = fluxoCaixaService.criar(dto);

    assertNotNull(response);
    assertEquals(fluxoGeradoId, response.id());
    assertEquals(coletivoId, response.coletivoId());
    assertEquals(membroId, response.membroResponsavelId());
    assertEquals(TipoMovimentacao.ENTRADA, response.tipo());
    assertEquals(valor, response.valor());
    assertEquals(StatusAtivoInativo.ATIVO, response.statusAtivoInativo());
    assertEquals(1, response.comprovantes().size());
    assertEquals(comprovanteGeradoId, response.comprovantes().get(0).id());

    verify(coletivoRepository, times(1)).findById(coletivoId);
    verify(membroRepository, times(1)).findById(membroId);
    verify(fluxoCaixaRepository, times(1)).save(any(FluxoCaixa.class));
    verify(comprovanteRepository, times(1)).saveAll(anyList());
  }

  @Test
  @DisplayName("TU18 - Criar movimentação com coletivo inexistente")
  void deveImpedirCriacaoDeMovimentacaoQuandoColetivoNaoExiste() {
    // valores mockados de forma aleatória
    UUID coletivoInexistenteId = UUID.randomUUID();
    UUID membroId = UUID.randomUUID();

    FluxoCaixaRequestDto dto = new FluxoCaixaRequestDto(
      coletivoInexistenteId,
      membroId,
      TipoMovimentacao.SAIDA,
      CategoriaMovimentacao.DOACAO,
      "Compra de materiais para evento interno",
      new BigDecimal("80.00"),
      LocalDate.of(2026, 11, 12),
      List.of()
    );

    when(coletivoRepository.findById(coletivoInexistenteId)).thenReturn(Optional.empty());

    IllegalArgumentException exception = assertThrows(
      IllegalArgumentException.class,
      () -> fluxoCaixaService.criar(dto)
    );

    assertEquals("Coletivo não encontrado com ID: " + coletivoInexistenteId, exception.getMessage());

    verify(coletivoRepository, times(1)).findById(coletivoInexistenteId);
    verify(membroRepository, never()).findById(any());
    verify(fluxoCaixaRepository, never()).save(any());
    verify(comprovanteRepository, never()).saveAll(any());
  }
}