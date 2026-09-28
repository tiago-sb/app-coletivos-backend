package br.com.coletivos.complaint.repository;

import br.com.coletivos.common.model.StatusAtivoInativo;
import br.com.coletivos.complaint.model.Denuncia;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface DenunciaRepository extends JpaRepository<Denuncia, UUID> {
    // Lista todas as denúncias ativas 
    // ordenadas por data, mais recentes primeiro
    List<Denuncia> findByStatusAtivoInativoOrderByDataDesc(StatusAtivoInativo status);

    // Busca uma denúncia ativa específica por ID
    Optional<Denuncia> findByIdAndStatusAtivoInativo(UUID id, StatusAtivoInativo status);
}