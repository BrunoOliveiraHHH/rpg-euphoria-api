package com.rpgeuphoriaapi.model.mapper;

import com.rpgeuphoriaapi.model.domain.dto.UsuarioDTO;
import com.rpgeuphoriaapi.model.entity.Usuario;
import org.springframework.stereotype.Component;

@Component
public class UsuarioMapper implements GenericMapper<UsuarioDTO, Usuario> {


    @Override
    public UsuarioDTO toDTO(Usuario entity) {
        if(entity == null) return null;

        return new UsuarioDTO(
                entity.getId(),
                entity.getNome(),
                entity.getEmail(),
               null,
                entity.getNomeExibicao(),
                entity.getStatusOnline(),
                entity.getTipoUsuario(),
                entity.getServidorConectado(),
                entity.getAtivo(),
                entity.getDataCadastro(),
                entity.getNotificacoesAtivas()
        );
    }

    @Override
    public Usuario toEntity(UsuarioDTO dto) {
        if(dto == null) return null;

        Usuario entity = new Usuario();

        entity.setId(dto.id());
        entity.setNome(dto.nome());
        entity.setEmail(dto.email());
        entity.setStatusOnline(dto.statusOnline());
        entity.setTipoUsuario(dto.tipoUsuario());
        entity.setServidorConectado(dto.servidorConectado());
        entity.setAtivo(dto.ativo());
        entity.setDataCadastro(dto.dataCadastro());
        entity.setNotificacoesAtivas(dto.notificacoesAtivas());
        entity.setNomeExibicao(dto.nomeExibicao());
        if(dto.senha() != null) entity.setSenha(dto.senha());

        return entity;
    }

    @Override
    public void updateEntity(Usuario entityDB, Usuario input) {
        entityDB.setNome(input.getNome());
        entityDB.setEmail(input.getEmail());
        entityDB.setStatusOnline(input.getStatusOnline());
        entityDB.setTipoUsuario(input.getTipoUsuario());
        entityDB.setServidorConectado(input.getServidorConectado());
        entityDB.setAtivo(input.getAtivo());
        entityDB.setDataCadastro(input.getDataCadastro());
        entityDB.setNotificacoesAtivas(input.getNotificacoesAtivas());
        entityDB.setNomeExibicao(input.getNomeExibicao());
    }
}