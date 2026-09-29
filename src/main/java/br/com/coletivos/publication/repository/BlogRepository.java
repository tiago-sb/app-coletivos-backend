package br.com.coletivos.publication.repository;

import br.com.coletivos.publication.model.Blog;

import br.com.coletivos.common.model.StatusPublicacao;
import br.com.coletivos.common.model.VisibilidadePublico;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface BlogRepository extends JpaRepository<Blog, UUID> {
  // Listagem de posts de blog publicados de um coletivo específico
  List<Blog> findByColetivoIdAndStatusPublicacaoOrderByTituloAsc(
    UUID coletivoId, 
    StatusPublicacao statusPublicacao
  );

  // Listagem de post do blog 
  // de um coletivo categorizada
  List<Blog> findByColetivoIdAndCategoriaAndStatusPublicacao(
    UUID coletivoId, 
    String categoria, 
    StatusPublicacao statusPublicacao
  );

  // Posts públicos de um coletivo
  List<Blog> findByColetivoIdAndStatusPublicacaoAndVisibilidadePublico(
    UUID coletivoId,
    StatusPublicacao statusPublicacao,
    VisibilidadePublico visibilidadePublico
  );
}