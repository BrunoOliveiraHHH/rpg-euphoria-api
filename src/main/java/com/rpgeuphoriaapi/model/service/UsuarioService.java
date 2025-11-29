package com.rpgeuphoriaapi.model.service;

import com.rpgeuphoriaapi.model.domain.dto.UsuarioDTO;
import com.rpgeuphoriaapi.model.domain.filter.UsuarioFilter;
import com.rpgeuphoriaapi.model.enums.StatusOnline;
import com.rpgeuphoriaapi.model.enums.TipoUsuario;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public interface UsuarioService extends GenericService<UsuarioDTO, UsuarioFilter> {

    Optional<UsuarioDTO> findByNome(String nome);

    Optional<UsuarioDTO> findByEmail(String email);

    List<UsuarioDTO> findByStatusOnline(StatusOnline statusOnline);

    List<UsuarioDTO> findByTipoUsuario(TipoUsuario tipoUsuario);

    void updatePassword(Long usuarioId, String novaSenha);

    boolean validatePassword(Long usuarioId, String senha);

    Optional<UsuarioDTO> login(String login, String senha);

    boolean existsByNome(String nome);

    boolean existsByEmail(String email);

    long countUsuariosOnline();

    long countUsuariosAtivos();

    UsuarioDTO activateUser(Long id);

    UsuarioDTO deactivateUser(Long id);

}
