package br.com.coletivos.cash.service;

import br.com.coletivos.cash.dto.FluxoCaixaComprovanteRequestDto;
import br.com.coletivos.cash.dto.FluxoCaixaComprovanteResponseDto;
import br.com.coletivos.cash.model.FluxoCaixa;
import br.com.coletivos.cash.model.FluxoCaixaComprovante;
import br.com.coletivos.cash.repository.FluxoCaixaComprovanteRepository;
import br.com.coletivos.cash.repository.FluxoCaixaRepository;
import br.com.coletivos.common.model.StatusAtivoInativo;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class FluxoCaixaComprovanteServiceTest {

  @Mock
  private FluxoCaixaComprovanteRepository comprovanteRepository;

  @Mock
  private FluxoCaixaRepository fluxoCaixaRepository;

  @InjectMocks
  private FluxoCaixaComprovanteService comprovanteService;

  @Test
  @DisplayName("TU17 - Adicionar comprovante com sucesso")
  void deveAdicionarComprovanteAUmaMovimentacaoAtivaComSucesso() {
    // valores mockados de forma aleatória
    UUID fluxoCaixaId = UUID.randomUUID();
    UUID comprovanteGeradoId = UUID.randomUUID();
    String url = "coletivos.com/nota-fiscal-099.pdf";

    FluxoCaixaComprovanteRequestDto dto = new FluxoCaixaComprovanteRequestDto(url);

    FluxoCaixa fluxoAtivo = new FluxoCaixa();
    fluxoAtivo.setId(fluxoCaixaId);
    fluxoAtivo.setStatusAtivoInativo(StatusAtivoInativo.ATIVO);

    when(fluxoCaixaRepository.findByIdAndStatusAtivoInativo(fluxoCaixaId, StatusAtivoInativo.ATIVO))
      .thenReturn(Optional.of(fluxoAtivo));

    when(comprovanteRepository.save(any(FluxoCaixaComprovante.class))).thenAnswer(invocation -> {
      FluxoCaixaComprovante salvo = invocation.getArgument(0);
      salvo.setId(comprovanteGeradoId);
      return salvo;
    });

    FluxoCaixaComprovanteResponseDto response = comprovanteService.adicionarComprovante(fluxoCaixaId, dto);

    assertNotNull(response);
    assertEquals(comprovanteGeradoId, response.id());
    assertEquals(fluxoCaixaId, response.fluxoCaixaId());
    assertEquals(url, response.urlComprovante());

    verify(fluxoCaixaRepository, times(1))
      .findByIdAndStatusAtivoInativo(fluxoCaixaId, StatusAtivoInativo.ATIVO);
    verify(comprovanteRepository, times(1)).save(any(FluxoCaixaComprovante.class));
  }
}