package com.rpgeuphoriaapi.model.repository;

import com.rpgeuphoriaapi.model.entity.Usuario;
import com.rpgeuphoriaapi.model.enums.StatusAtivoInativo;
import com.rpgeuphoriaapi.model.enums.StatusOnline;
import com.rpgeuphoriaapi.model.enums.TipoUsuario;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long>, JpaSpecificationExecutor<Usuario> {

    // === MÉTODOS DE EXISTÊNCIA E VERIFICAÇÃO ===
    boolean existsByNome(String nome);
    boolean existsByEmail(String email);

    @Query("SELECT COUNT(u) > 0 FROM Usuario u WHERE u.nome = :nome AND u.id <> :id")
    boolean existsByNomeAndIdNot(@Param("nome") String nome, @Param("id") Long id);

    @Query("SELECT COUNT(u) > 0 FROM Usuario u WHERE u.email = :email AND u.id <> :id")
    boolean existsByEmailAndIdNot(@Param("email") String email, @Param("id") Long id);

    // === MÉTODOS DE BUSCA POR CAMPO ÚNICO ===
    Optional<Usuario> findByNome(String nome);
    Optional<Usuario> findByEmail(String email);
    Optional<Usuario> findByNomeOrEmail(String nome, String email);

    // === MÉTODOS DE BUSCA POR ENUMS ===
    List<Usuario> findByStatusOnline(StatusOnline statusOnline);
    List<Usuario> findByTipoUsuario(TipoUsuario tipoUsuario);
    List<Usuario> findByAtivo(StatusAtivoInativo ativo);

    // === MÉTODOS DE BUSCA POR STRING ===
    List<Usuario> findByServidorConectado(String servidorConectado);
    List<Usuario> findByNotificacoesAtivasTrue();
    List<Usuario> findByNotificacoesAtivasFalse();

    // === MÉTODOS DE CONTAGEM ===
    long countByStatusOnline(StatusOnline statusOnline);
    long countByTipoUsuario(TipoUsuario tipoUsuario);
    long countByAtivo(StatusAtivoInativo ativo);

    // === MÉTODOS COM QUERIES PERSONALIZADAS ===
    @Query("SELECT u FROM Usuario u WHERE u.nome = :nome AND u.senha = :senha")
    Optional<Usuario> findByNomeAndSenha(@Param("nome") String nome, @Param("senha") String senha);

    @Query("SELECT u FROM Usuario u WHERE LOWER(u.nome) LIKE LOWER(CONCAT('%', :nome, '%'))")
    List<Usuario> findByNomeContainingIgnoreCase(@Param("nome") String nome);

    @Query("SELECT u FROM Usuario u WHERE LOWER(u.email) LIKE LOWER(CONCAT('%', :email, '%'))")
    List<Usuario> findByEmailContainingIgnoreCase(@Param("email") String email);

    @Query("SELECT u FROM Usuario u WHERE LOWER(u.nomeExibicao) LIKE LOWER(CONCAT('%', :nomeExibicao, '%'))")
    List<Usuario> findByNomeExibicaoContainingIgnoreCase(@Param("nomeExibicao") String nomeExibicao);

    // === MÉTODOS COMBINADOS ===
    List<Usuario> findByAtivoAndStatusOnline(StatusAtivoInativo ativo, StatusOnline statusOnline);
    List<Usuario> findByTipoUsuarioAndAtivo(TipoUsuario tipoUsuario, StatusAtivoInativo ativo);

    // === MÉTODOS COM PAGINAÇÃO ===
    Page<Usuario> findByAtivo(StatusAtivoInativo ativo, Pageable pageable);
    Page<Usuario> findByTipoUsuario(TipoUsuario tipoUsuario, Pageable pageable);
    Page<Usuario> findByStatusOnline(StatusOnline statusOnline, Pageable pageable);

    // === MÉTODOS COM DATAS ===
    List<Usuario> findByDataCadastroAfter(LocalDateTime data);
    List<Usuario> findByDataCadastroBefore(LocalDateTime data);
    List<Usuario> findByDataCadastroBetween(LocalDateTime start, LocalDateTime end);

    // === MÉTODOS AVANÇADOS ===
    @Query("SELECT u FROM Usuario u WHERE u.ativo = 'ATIVO' AND u.statusOnline = 'ONLINE'")
    List<Usuario> findUsuariosAtivosEOnline();

    @Query("SELECT COUNT(u) FROM Usuario u WHERE u.ativo = 'ATIVO'")
    long countUsuariosAtivos();

    @Query("SELECT u.servidorConectado, COUNT(u) FROM Usuario u WHERE u.servidorConectado IS NOT NULL GROUP BY u.servidorConectado")
    List<Object[]> countUsuariosPorServidor();

    // Busca para autenticação
    @Query("SELECT u FROM Usuario u WHERE (u.nome = :login OR u.email = :login) AND u.ativo = 'ATIVO'")
    Optional<Usuario> findParaLogin(@Param("login") String login);
}