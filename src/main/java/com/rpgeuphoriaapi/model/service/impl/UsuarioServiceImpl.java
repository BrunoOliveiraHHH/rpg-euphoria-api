package com.rpgeuphoriaapi.model.service.impl;

import com.rpgeuphoriaapi.model.domain.dto.UsuarioDTO;
import com.rpgeuphoriaapi.model.domain.filter.UsuarioFilter;
import com.rpgeuphoriaapi.model.entity.Usuario;
import com.rpgeuphoriaapi.model.enums.StatusAtivoInativo;
import com.rpgeuphoriaapi.model.enums.StatusOnline;
import com.rpgeuphoriaapi.model.enums.TipoUsuario;
import com.rpgeuphoriaapi.model.mapper.UsuarioMapper;
import com.rpgeuphoriaapi.model.repository.UsuarioRepository;
import com.rpgeuphoriaapi.model.service.UsuarioService;
import com.rpgeuphoriaapi.model.util.PasswordUtil;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Slf4j
@Service
@RequiredArgsConstructor
public class UsuarioServiceImpl implements UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final UsuarioMapper usuarioMapper;

    @Override
    @Transactional(readOnly = true)
    public Optional<UsuarioDTO> findById(Long id) {
        log.info("Buscando usuário por ID: {}", id);
        return usuarioRepository.findById(id)
                .map(usuarioMapper::toDTO);
    }

    @Override
    @Transactional(readOnly = true)
    public List<UsuarioDTO> findAll() {
        log.info("Buscando todos os usuários");
        return usuarioRepository.findAll()
                .stream()
                .map(usuarioMapper::toDTO)
                .toList();
    }

    @Override
    @Transactional
    public UsuarioDTO save(UsuarioDTO dto) {
        log.info("Salvando usuário: {}", dto.nome());

        if (!dto.isNovo()) {
            throw new RuntimeException("Para criar um usuário, o ID deve ser nulo");
        }

        validarUsuarioUnico(dto.nome(), dto.email(), null);

        Usuario usuario = usuarioMapper.toEntity(dto);
        configurarUsuarioNovo(usuario);

        if (dto.temSenha()) {
            usuario.setSenha(PasswordUtil.encryptPassword(dto.senha()));
        }

        Usuario savedUsuario = usuarioRepository.save(usuario);
        log.info("Usuário salvo com ID: {}", savedUsuario.getId());

        return usuarioMapper.toDTO(savedUsuario);
    }

    @Override
    @Transactional
    public UsuarioDTO update(UsuarioDTO dto) {
        log.info("Atualizando usuário ID: {}", dto.id());

        if (dto.isNovo()) {
            throw new RuntimeException("Para atualizar um usuário, o ID é obrigatório");
        }

        Usuario existingUsuario = usuarioRepository.findById(dto.id())
                .orElseThrow(() -> new EntityNotFoundException("Usuário não encontrado com ID: " + dto.id()));

        validarUsuarioUnico(dto.nome(), dto.email(), dto.id());

        Usuario input = usuarioMapper.toEntity(dto);

        usuarioMapper.updateEntity(existingUsuario, input);

        if (dto.temSenha()) {
            existingUsuario.setSenha(PasswordUtil.encryptPassword(dto.senha()));
            log.info("Senha atualizada para usuário ID: {}", dto.id());
        }

        Usuario updatedUsuario = usuarioRepository.save(existingUsuario);
        log.info("Usuário atualizado com sucesso: {}", dto.id());

        return usuarioMapper.toDTO(updatedUsuario);
    }

    @Override
    @Transactional
    public void updatePassword(Long usuarioId, String novaSenha) {
        log.info("Atualizando senha do usuário ID: {}", usuarioId);

        Usuario usuario = usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new EntityNotFoundException("Usuário não encontrado com ID: " + usuarioId));

        usuario.setSenha(PasswordUtil.encryptPassword(novaSenha));
        usuarioRepository.save(usuario);

        log.info("Senha atualizada com sucesso para usuário ID: {}", usuarioId);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean validatePassword(Long usuarioId, String senha) {
        log.debug("Validando senha do usuário ID: {}", usuarioId);

        Usuario usuario = usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new EntityNotFoundException("Usuário não encontrado com ID: " + usuarioId));

        return PasswordUtil.isPasswordEqual(senha, usuario.getSenha());
    }

    @Override
    @Transactional
    public void delete(Long id) {
        log.info("Deletando usuário por ID: {}", id);

        try {
            if (!usuarioRepository.existsById(id)) {
                throw new EntityNotFoundException("Usuário não encontrado com ID: " + id);
            }
            usuarioRepository.deleteById(id);
            log.info("Usuário deletado com sucesso: {}", id);

        } catch (DataIntegrityViolationException e) {
            log.error("Erro de integridade ao deletar usuário ID: {}", id, e);
            throw new RuntimeException("Não é possível excluir o usuário pois existem registros dependentes");
        }
    }

    @Override
    @Transactional(readOnly = true)
    public Page<UsuarioDTO> search(UsuarioFilter filter, Pageable pageable) {
        log.info("Pesquisando usuários com filtro: {}", filter);
        return usuarioRepository.findAll(pageable)
                .map(usuarioMapper::toDTO);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean existsByNome(String nome) {
        return usuarioRepository.existsByNome(nome);
    }

    @Override
    @Transactional(readOnly = true)
    public boolean existsByEmail(String email) {
        return usuarioRepository.existsByEmail(email);
    }

    @Override
    @Transactional
    public UsuarioDTO activateUser(Long id) {
        return alterarStatusUsuario(id, StatusAtivoInativo.ATIVO, "ativando");
    }

    @Override
    @Transactional
    public UsuarioDTO deactivateUser(Long id) {
        return alterarStatusUsuario(id, StatusAtivoInativo.INATIVO, "desativando");
    }

    @Transactional(readOnly = true)
    public Optional<UsuarioDTO> findByNome(String nome) {
        return usuarioRepository.findByNome(nome)
                .map(usuarioMapper::toDTO);
    }

    @Transactional(readOnly = true)
    public Optional<UsuarioDTO> findByEmail(String email) {
        return usuarioRepository.findByEmail(email)
                .map(usuarioMapper::toDTO);
    }

    @Transactional(readOnly = true)
    public List<UsuarioDTO> findByStatusOnline(StatusOnline statusOnline) {
        return usuarioRepository.findByStatusOnline(statusOnline)
                .stream()
                .map(usuarioMapper::toDTO)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<UsuarioDTO> findByTipoUsuario(TipoUsuario tipoUsuario) {
        return usuarioRepository.findByTipoUsuario(tipoUsuario)
                .stream()
                .map(usuarioMapper::toDTO)
                .toList();
    }

    @Transactional(readOnly = true)
    public long countUsuariosOnline() {
        return usuarioRepository.countByStatusOnline(StatusOnline.ONLINE);
    }

    @Transactional(readOnly = true)
    public long countUsuariosAtivos() {
        return usuarioRepository.countByAtivo(StatusAtivoInativo.ATIVO);
    }

    @Transactional(readOnly = true)
    public Optional<UsuarioDTO> login(String login, String senha) {
        return usuarioRepository.findParaLogin(login)
                .filter(usuario -> PasswordUtil.isPasswordEqual(senha, usuario.getSenha()))
                .map(usuarioMapper::toDTO);
    }

    private UsuarioDTO alterarStatusUsuario(Long id, StatusAtivoInativo status, String acao) {
        log.info("{} usuário ID: {}", acao, id);

        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Usuário não encontrado com ID: " + id));

        usuario.setAtivo(status);

        if (status == StatusAtivoInativo.INATIVO) {
            usuario.setStatusOnline(StatusOnline.OFFLINE);
        }

        Usuario updatedUsuario = usuarioRepository.save(usuario);
        log.info("Usuário {} com sucesso: {}", acao, id);

        return usuarioMapper.toDTO(updatedUsuario);
    }

    private void validarUsuarioUnico(String nome, String email, Long id) {
        if (id == null) {
            if (usuarioRepository.existsByNome(nome)) {
                throw new RuntimeException("Nome de usuário já está em uso: " + nome);
            }
            if (usuarioRepository.existsByEmail(email)) {
                throw new RuntimeException("Email já está em uso: " + email);
            }
        } else {
            if (usuarioRepository.existsByNomeAndIdNot(nome, id)) {
                throw new RuntimeException("Nome de usuário já está em uso: " + nome);
            }
            if (usuarioRepository.existsByEmailAndIdNot(email, id)) {
                throw new RuntimeException("Email já está em uso: " + email);
            }
        }
    }

    private void configurarUsuarioNovo(Usuario usuario) {
        usuario.setDataCadastro(LocalDateTime.now());
        usuario.setAtivo(StatusAtivoInativo.ATIVO);
        usuario.setStatusOnline(StatusOnline.OFFLINE);

        if (usuario.getTipoUsuario() == null) {
            usuario.setTipoUsuario(TipoUsuario.JOGADOR);
        }

        if (usuario.getNotificacoesAtivas() == null) {
            usuario.setNotificacoesAtivas(true);
        }
    }
}