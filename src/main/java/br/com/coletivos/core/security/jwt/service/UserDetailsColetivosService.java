package br.com.coletivos.core.security.jwt.service;

import br.com.coletivos.member.repository.MembroRepository;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserDetailsColetivosService implements UserDetailsService {
  private final MembroRepository membroRepository;

  public UserDetailsColetivosService(MembroRepository membroRepository){
    this.membroRepository = membroRepository;
  }

  @Override
  public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
    var membro = membroRepository.findByEmail(email)
      .orElseThrow(() -> new UsernameNotFoundException("Usuário não encontrado com o e-mail: " + email));

    return User.builder()
      .username(membro.getEmail())
      .password(membro.getSenha())
      .authorities("ROLE_USER")
      .build();
  }
}