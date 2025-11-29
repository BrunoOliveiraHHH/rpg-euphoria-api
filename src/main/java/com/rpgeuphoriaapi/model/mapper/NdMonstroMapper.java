package com.rpgeuphoriaapi.model.mapper;

import com.rpgeuphoriaapi.model.domain.dto.NdMonstroDTO;
import com.rpgeuphoriaapi.model.entity.NdMonstro;
import com.rpgeuphoriaapi.model.mapper.GenericMapper;
import org.springframework.stereotype.Component;

@Component
public class NdMonstroMapper implements GenericMapper<NdMonstroDTO, NdMonstro> {

    @Override
    public NdMonstroDTO toDTO(NdMonstro entity) {
        if(entity == null) return null;

        return new NdMonstroDTO(
                entity.getIdNdMonstro(),
                entity.getNd(),
                entity.getBp(),
                entity.getXp()
        );
    }

    @Override
    public NdMonstro toEntity(NdMonstroDTO dto) {
        if(dto == null) return null;

        NdMonstro entity = new NdMonstro();

        entity.setIdNdMonstro(dto.idNdMonstro());
        entity.setNd(dto.nd());
        entity.setBp(dto.bp());
        entity.setXp(dto.xp());

        return entity;
    }

    @Override
    public void updateEntity(NdMonstro entityDB, NdMonstro input) {
        if(entityDB == null || input == null) return;

        entityDB.setIdNdMonstro(input.getIdNdMonstro());
        entityDB.setNd(input.getNd());
        entityDB.setBp(input.getBp());
        entityDB.setXp(input.getXp());
    }
}