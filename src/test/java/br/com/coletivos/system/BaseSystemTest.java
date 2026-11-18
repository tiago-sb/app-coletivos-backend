package br.com.coletivos.system;

import org.junit.jupiter.api.BeforeEach;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;

import java.util.List;

public abstract class BaseSystemTest {

  @Autowired
  protected JdbcTemplate jdbcTemplate;

  @BeforeEach
  void limparTodasAsTabelasDoBanco() {
    List<String> tabelas = jdbcTemplate.queryForList(
      """
      SELECT tablename
      FROM pg_tables
      WHERE schemaname = 'public'
        AND tablename <> 'flyway_schema_history'
      """,
      String.class
    );

    if (!tabelas.isEmpty()) {
      String listaTabelas = String.join(", ", tabelas);
      jdbcTemplate.execute("TRUNCATE TABLE " + listaTabelas + " RESTART IDENTITY CASCADE");
    }
  }
}