package com.rpgeuphoriaapi.model.mapper;

import com.rpgeuphoriaapi.model.domain.dto.TipoArmaduraDTO;
import com.rpgeuphoriaapi.model.entity.TipoArmadura;
import com.rpgeuphoriaapi.model.mapper.GenericMapper;
import org.springframework.stereotype.Component;

@Component
public class TipoArmaduraMapper implements GenericMapper<TipoArmaduraDTO, TipoArmadura> {

    @Override
    public TipoArmaduraDTO toDTO(TipoArmadura entity) {
        if(entity == null) return null;

        return new TipoArmaduraDTO(
                entity.getIdTipoArmadura(),
                entity.getNome()
        );
    }

    @Override
    public TipoArmadura toEntity(TipoArmaduraDTO dto) {
        if(dto == null) return null;

        TipoArmadura entity = new TipoArmadura();

        entity.setIdTipoArmadura(dto.idTipoArmadura());
        entity.setNome(dto.nome());

        return entity;
    }

    @Override
    public void updateEntity(TipoArmadura entityDB, TipoArmadura input) {
        if(entityDB == null || input == null) return;

        entityDB.setIdTipoArmadura(input.getIdTipoArmadura());
        entityDB.setNome(input.getNome());
    }
}