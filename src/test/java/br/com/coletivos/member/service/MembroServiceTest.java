package br.com.coletivos.member.service;

import br.com.coletivos.common.model.StatusAtivoInativo;
import br.com.coletivos.member.model.Membro;
import br.com.coletivos.member.repository.MembroRepository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class MembroServiceTest {

  @Mock
  private MembroRepository membroRepository;

  @Mock
  private PasswordEncoder passwordEncoder;

  @InjectMocks
  private MembroService membroService;

  @Test
  @DisplayName("TU04 - Cadastro de membro com sucesso")
  void deveCadastrarNovoMembroGerandoIdECriptografandoSenha() {
    Membro novoMembro = new Membro();
    novoMembro.setNome("Usuário Teste");
    novoMembro.setEmail("usuario_teste@gmail.com");
    novoMembro.setMatricula("11111111");
    novoMembro.setCpf("11111111111");
    novoMembro.setSenha("senha_teste_usuario");
    novoMembro.setStatusAtivoInativo(StatusAtivoInativo.ATIVO);

    when(passwordEncoder.encode("senha_teste_usuario")).thenReturn("senha_teste_usuario_criptografada");
    when(membroRepository.save(any(Membro.class))).thenAnswer(invocation -> invocation.getArgument(0));

    Membro membroSalvo = membroService.salvar(novoMembro);

    assertNotNull(membroSalvo);
    assertNotNull(membroSalvo.getMembroId());
    assertEquals("senha_teste_usuario_criptografada", membroSalvo.getSenha());
    assertEquals("Usuário Teste", membroSalvo.getNome());

    verify(passwordEncoder, times(1)).encode("senha_teste_usuario");
    verify(membroRepository, times(1)).save(novoMembro);
  }

  @Test
  @DisplayName("TU05: Busca de membro por ID inexistente")
  void deveLancarExcecaoAoBuscarMembroPorIdInexistente() {
    UUID idInexistente = UUID.randomUUID();
    when(membroRepository.findById(idInexistente)).thenReturn(Optional.empty());

    RuntimeException exception = assertThrows(
      RuntimeException.class,
      () -> membroService.buscarPorId(idInexistente)
    );

    assertEquals("Membro não encontrado com ID: " + idInexistente, exception.getMessage());
    verify(membroRepository, times(1)).findById(idInexistente);
  }
}