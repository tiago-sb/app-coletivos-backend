package br.com.coletivos.publication.repository;

import br.com.coletivos.common.model.StatusAtivoInativo;
import br.com.coletivos.publication.model.Comentario;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Repository
public interface ComentarioRepository extends JpaRepository<Comentario, UUID> {
  // comentários ativos de uma publicação específica
  List<Comentario> findByPublicacaoIdAndStatusAtivoInativoOrderByDataComentarioDesc(
    UUID publicacaoId, 
    StatusAtivoInativo status
  );

  // contagem da quantidade de comentários em uma publicação
  long countByPublicacaoIdAndStatusAtivoInativo(
    UUID publicacaoId, 
    StatusAtivoInativo status
  );

  // comentários de um membro em publicações
  List<Comentario> findByMembroMembroIdAndStatusAtivoInativoOrderByDataComentarioDesc(
    UUID membroId, 
    StatusAtivoInativo status
  );

  // buscar um comentário ativo específico
  Optional<Comentario> findByIdAndPublicacaoIdAndStatusAtivoInativo(
    UUID id, 
    UUID publicacaoId, 
    StatusAtivoInativo status
  );

  // consulta otimizada trazendo os dados do membro
  @Query("""
         SELECT c FROM Comentario c
         LEFT JOIN FETCH c.membro
         WHERE c.publicacao.id = :publicacaoId
           AND c.statusAtivoInativo = :status
         ORDER BY c.dataComentario DESC
         """)
  List<Comentario> buscarComentariosComAutor(
    @Param("publicacaoId") UUID publicacaoId, 
    @Param("status") StatusAtivoInativo status
  );
}
