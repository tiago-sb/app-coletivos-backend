package br.com.coletivos.paper.service;

import br.com.coletivos.paper.model.Paper;
import br.com.coletivos.paper.repository.PaperRepository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PaperServiceTest {

  @Mock
  private PaperRepository paperRepository;

  @InjectMocks
  private PaperService paperService;

  @Test
  @DisplayName("TU07 - Cadastro de papel com sucesso")
  void deveCadastrarPapelGerandoIdAutomaticamente() {
    Paper paper = new Paper();
    paper.setNome("TESOUREIRO");
    paper.setDescricao("Responsável pela gestão financeira e prestação de contas");

    when(paperRepository.save(any(Paper.class))).thenAnswer(invocation -> invocation.getArgument(0));

    Paper paperSalvo = paperService.salvar(paper);

    assertNotNull(paperSalvo);
    assertNotNull(paperSalvo.getId());
    assertEquals("TESOUREIRO", paperSalvo.getNome());

    verify(paperRepository, times(1)).save(paper);
  }
}