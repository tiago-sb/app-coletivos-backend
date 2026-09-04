package br.com.coletivos.member.service;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.security.crypto.password.PasswordEncoder;

import br.com.coletivos.common.model.StatusAtivoInativo;
import br.com.coletivos.member.model.Membro;
import br.com.coletivos.member.repository.MembroRepository;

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

  public List<Membro> listarTodos() {
    return membroRepository.findAll();
  }

  public Membro buscarPorId(UUID id) {
    return membroRepository.findById(id)
        .orElseThrow(() -> new RuntimeException("Membro não encontrado"));
  }

  public void deletar(UUID id) {
    membroRepository.deleteById(id);
  }

  public void desativar(UUID id) {
    var membro = buscarPorId(id);
    membro.setStatusAtivoInativo(StatusAtivoInativo.INATIVO); // Ajuste conforme os valores do seu Enum
    membroRepository.save(membro);
  }

  public Membro atualizar(UUID id, Membro membroAtualizado) {
    var membroExistente = buscarPorId(id);
    
    membroExistente.setNome(membroAtualizado.getNome());
    membroExistente.setMatricula(membroAtualizado.getMatricula());
    membroExistente.setCpf(membroAtualizado.getCpf());
    membroExistente.setEmail(membroAtualizado.getEmail());
    membroExistente.setStatusAtivoInativo(membroAtualizado.getStatusAtivoInativo());

    // Atualiza e criptografa a senha apenas se uma nova senha foi enviada
    if (membroAtualizado.getSenha() != null && !membroAtualizado.getSenha().trim().isEmpty()) {
        membroExistente.setSenha(passwordEncoder.encode(membroAtualizado.getSenha()));
    }

    return membroRepository.save(membroExistente);
  }
}
