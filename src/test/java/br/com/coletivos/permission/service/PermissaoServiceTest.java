package br.com.coletivos.permission.service;

import br.com.coletivos.permission.model.Permissao;
import br.com.coletivos.permission.repository.PermissaoRepository;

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
class PermissaoServiceTest {

  @Mock
  private PermissaoRepository permissaoRepository;

  @InjectMocks
  private PermissaoService permissaoService;

  @Test
  @DisplayName("TU06 - Cadastro de permissão com sucesso")
  void deveCadastrarPermissaoGerandoIdAutomaticamente() {
    Permissao permissao = new Permissao();
    permissao.setNome("GERENCIAR_FINANCAS");
    permissao.setDescricao("Permite lançar e editar movimentações financeiras do coletivo");

    when(permissaoRepository.save(any(Permissao.class))).thenAnswer(invocation -> invocation.getArgument(0));

    Permissao permissaoSalva = permissaoService.salvar(permissao);

    assertNotNull(permissaoSalva);
    assertNotNull(permissaoSalva.getId());
    assertEquals("GERENCIAR_FINANCAS", permissaoSalva.getNome());

    verify(permissaoRepository, times(1)).save(permissao);
  }
}