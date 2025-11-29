package com.rpgeuphoriaapi.model.mapper;

import com.rpgeuphoriaapi.model.domain.dto.TipoMonstroDTO;
import com.rpgeuphoriaapi.model.entity.TipoMonstro;
import com.rpgeuphoriaapi.model.mapper.GenericMapper;
import org.springframework.stereotype.Component;

@Component
public class TipoMonstroMapper implements GenericMapper<TipoMonstroDTO, TipoMonstro> {

    @Override
    public TipoMonstroDTO toDTO(TipoMonstro entity) {
        if(entity == null) return null;

        return new TipoMonstroDTO(
                entity.getIdTipoMonstro(),
                entity.getNome(),
                entity.getDescricao()
        );
    }

    @Override
    public TipoMonstro toEntity(TipoMonstroDTO dto) {
        if(dto == null) return null;

        TipoMonstro entity = new TipoMonstro();

        entity.setIdTipoMonstro(dto.idTipoMonstro());
        entity.setNome(dto.nome());
        entity.setDescricao(dto.descricao());

        return entity;
    }

    @Override
    public void updateEntity(TipoMonstro entityDB, TipoMonstro input) {
        if(entityDB == null || input == null) return;

        entityDB.setIdTipoMonstro(input.getIdTipoMonstro());
        entityDB.setNome(input.getNome());
        entityDB.setDescricao(input.getDescricao());
    }
}