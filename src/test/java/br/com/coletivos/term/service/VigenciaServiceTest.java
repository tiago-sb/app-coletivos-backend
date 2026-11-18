package br.com.coletivos.term.service;

import br.com.coletivos.bond.model.Vinculo;
import br.com.coletivos.bond.repository.VinculoRepository;
import br.com.coletivos.common.model.StatusAtivoInativo;
import br.com.coletivos.paper.model.Paper;
import br.com.coletivos.paper.repository.PaperRepository;
import br.com.coletivos.term.dto.VigenciaDto;
import br.com.coletivos.term.model.Vigencia;
import br.com.coletivos.term.repository.VigenciaRepository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
// import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
// import static org.mockito.Mockito.*;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class VigenciaServiceTest {

  @Mock
  private VigenciaRepository vigenciaRepository;

  @Mock
  private VinculoRepository vinculoRepository;

  @Mock
  private PaperRepository paperRepository;

  @InjectMocks
  private VigenciaService vigenciaService;

  @Test
  @DisplayName("TU08 - Criação de vigência com sucesso")
  void deveCriarVigenciaComSucessoAssociandoVinculoEPapel() {
    // valores mockados de forma aleatória
    UUID vinculoId = UUID.randomUUID();
    UUID papelId = UUID.randomUUID();
    LocalDate inicio = LocalDate.of(2026, 1, 1);
    LocalDate fim = LocalDate.of(2026, 12, 31);

    VigenciaDto dto = new VigenciaDto(vinculoId, papelId, inicio, fim, StatusAtivoInativo.ATIVO);

    Vinculo vinculo = new Vinculo();
    vinculo.setId(vinculoId);

    Paper papel = new Paper();
    papel.setId(papelId);

    when(vinculoRepository.findById(vinculoId)).thenReturn(Optional.of(vinculo));
    when(paperRepository.findById(papelId)).thenReturn(Optional.of(papel));
    when(vigenciaRepository.save(any(Vigencia.class))).thenAnswer(invocation -> invocation.getArgument(0));

    Vigencia vigenciaCriada = vigenciaService.criar(dto);

    assertNotNull(vigenciaCriada);
    assertEquals(vinculo, vigenciaCriada.getVinculo());
    assertEquals(papel, vigenciaCriada.getPapel());
    assertEquals(inicio, vigenciaCriada.getDataInicio());
    assertEquals(fim, vigenciaCriada.getDataFim());
    assertEquals(StatusAtivoInativo.ATIVO, vigenciaCriada.getStatusAtivoInativo());

    verify(vinculoRepository, times(1)).findById(vinculoId);
    verify(paperRepository, times(1)).findById(papelId);
    verify(vigenciaRepository, times(1)).save(any(Vigencia.class));
  }

  @Test
  @DisplayName("TU09 - Atualização de vigência com sucesso")
  void deveAtualizarVigenciaExistenteComSucesso() {
    // valores mockados de forma aleatória
    UUID vigenciaId = UUID.randomUUID();
    UUID vinculoId = UUID.randomUUID();
    UUID papelId = UUID.randomUUID();

    Vinculo vinculo = new Vinculo();
    vinculo.setId(vinculoId);

    Paper papel = new Paper();
    papel.setId(papelId);

    Vigencia vigenciaExistente = new Vigencia();
    vigenciaExistente.setId(vigenciaId);
    vigenciaExistente.setVinculo(vinculo);
    vigenciaExistente.setPapel(papel);
    vigenciaExistente.setDataInicio(LocalDate.of(2026, 1, 1));
    vigenciaExistente.setDataFim(LocalDate.of(2026, 6, 30));
    vigenciaExistente.setStatusAtivoInativo(StatusAtivoInativo.ATIVO);

    LocalDate novaDataInicio = LocalDate.of(2026, 2, 1);
    LocalDate novaDataFim = LocalDate.of(2026, 12, 31);
    VigenciaDto dtoAtualizado = new VigenciaDto(
      vinculoId, papelId, novaDataInicio, novaDataFim, StatusAtivoInativo.INATIVO
    );

    when(vigenciaRepository.findById(vigenciaId)).thenReturn(Optional.of(vigenciaExistente));
    when(vigenciaRepository.save(any(Vigencia.class))).thenAnswer(invocation -> invocation.getArgument(0));

    Vigencia resultado = vigenciaService.atualizar(vigenciaId, dtoAtualizado);

    assertNotNull(resultado);
    assertEquals(novaDataInicio, resultado.getDataInicio());
    assertEquals(novaDataFim, resultado.getDataFim());
    assertEquals(StatusAtivoInativo.INATIVO, resultado.getStatusAtivoInativo());

    verify(vigenciaRepository, times(1)).findById(vigenciaId);
    verify(vigenciaRepository, times(1)).save(vigenciaExistente);
  }
}