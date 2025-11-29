package com.rpgeuphoriaapi.model.mapper;

import com.rpgeuphoriaapi.model.domain.dto.MoedaDTO;
import com.rpgeuphoriaapi.model.entity.Moeda;
import com.rpgeuphoriaapi.model.mapper.GenericMapper;
import org.springframework.stereotype.Component;

@Component
public class MoedaMapper implements GenericMapper<MoedaDTO, Moeda> {

    @Override
    public MoedaDTO toDTO(Moeda entity) {
        if(entity == null) return null;

        return new MoedaDTO(
                entity.getIdMoeda(),
                entity.getNome()
        );
    }

    @Override
    public Moeda toEntity(MoedaDTO dto) {
        if(dto == null) return null;

        Moeda entity = new Moeda();

        entity.setIdMoeda(dto.idMoeda());
        entity.setNome(dto.nome());

        return entity;
    }

    @Override
    public void updateEntity(Moeda entityDB, Moeda input) {
        if(entityDB == null || input == null) return;

        entityDB.setIdMoeda(input.getIdMoeda());
        entityDB.setNome(input.getNome());
    }
}