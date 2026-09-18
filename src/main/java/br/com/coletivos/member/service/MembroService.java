package br.com.coletivos.member.service;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.security.crypto.password.PasswordEncoder;

import br.com.coletivos.common.model.StatusAtivoInativo;
import br.com.coletivos.member.model.Membro;
import br.com.coletivos.member.repository.MembroRepository;
import br.com.coletivos.member.dto.MembroResponseDto;
import br.com.coletivos.member.dto.AtualizarMembroDto;

@Service
public class MembroService {
  private final MembroRepository membroRepository;
  private final PasswordEncoder passwordEncoder;

  public MembroService(MembroRepository membroRepository, PasswordEncoder passwordEncoder) {
    this.membroRepository = membroRepository;
    this.passwordEncoder = passwordEncoder;
  }

  public Membro salvar(Membro membro) {
    if (membro.getMembroId() == null) {
      membro.setMembroId(UUID.randomUUID());
    }

    if (membro.getSenha() != null && !membro.getSenha().trim().isEmpty()) {
      var senhaCriptografada = passwordEncoder.encode(membro.getSenha());
      membro.setSenha(senhaCriptografada);
    }

    return membroRepository.save(membro);
  }

  public List<MembroResponseDto> listarTodos() {
    return membroRepository.findAll()
      .stream()
      .map(m -> new MembroResponseDto(
        m.getMembroId(),
        m.getNome(),
        m.getMatricula(),
        m.getCpf(),
        m.getEmail(),
        m.getStatusAtivoInativo()
      ))
      .toList();
  }

  public MembroResponseDto buscarPorId(UUID id) {
    Membro membro = membroRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("Membro não encontrado com ID: " + id));

    return new MembroResponseDto(
        membro.getMembroId(),
        membro.getNome(),
        membro.getMatricula(),
        membro.getCpf(),
        membro.getEmail(),
        membro.getStatusAtivoInativo()
    );
  }

  public void deletar(UUID id) {
    membroRepository.deleteById(id);
  }

  public void desativar(UUID id) {
    Membro membro = membroRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("Membro não encontrado com ID: " + id));

    membro.setStatusAtivoInativo(StatusAtivoInativo.INATIVO);
    membroRepository.save(membro);
  }

  public MembroResponseDto atualizar(UUID id, AtualizarMembroDto membroAtualizado) {
    var membroExistente = membroRepository.findById(id)
      .orElseThrow(() -> new RuntimeException("Membro não encontrado com ID: " + id));
    
    membroExistente.setNome(membroAtualizado.nome());
    membroExistente.setMatricula(membroAtualizado.matricula());
    membroExistente.setCpf(membroAtualizado.cpf());
    membroExistente.setEmail(membroAtualizado.email());
    membroExistente.setStatusAtivoInativo(membroAtualizado.statusAtivoInativo());

    // Atualiza e criptografa a senha apenas se uma nova senha foi enviada
    if (membroAtualizado.senha() != null && !membroAtualizado.senha().trim().isEmpty()) {
      membroExistente.setSenha(passwordEncoder.encode(membroAtualizado.senha()));
    }

    Membro membroSalvo = membroRepository.save(membroExistente);
    
    return new MembroResponseDto(
      membroSalvo.getMembroId(),
      membroSalvo.getNome(),
      membroSalvo.getMatricula(),
      membroSalvo.getCpf(),
      membroSalvo.getEmail(),
      membroSalvo.getStatusAtivoInativo()
    );
  }
}
