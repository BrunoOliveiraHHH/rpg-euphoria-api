package com.rpgeuphoriaapi.model.mapper;

import com.rpgeuphoriaapi.model.domain.dto.DurabilidadeDTO;
import com.rpgeuphoriaapi.model.entity.Durabilidade;
import com.rpgeuphoriaapi.model.mapper.GenericMapper;
import org.springframework.stereotype.Component;

@Component
public class DurabilidadeMapper implements GenericMapper<DurabilidadeDTO, Durabilidade> {

    @Override
    public DurabilidadeDTO toDTO(Durabilidade entity) {
        if(entity == null) return null;

        return new DurabilidadeDTO(
                entity.getIdDurabilidade(),
                entity.getDescricao()
        );
    }

    @Override
    public Durabilidade toEntity(DurabilidadeDTO dto) {
        if(dto == null) return null;

        Durabilidade entity = new Durabilidade();

        entity.setIdDurabilidade(dto.idDurabilidade());
        entity.setDescricao(dto.descricao());

        return entity;
    }

    @Override
    public void updateEntity(Durabilidade entityDB, Durabilidade input) {
        if(entityDB == null || input == null) return;

        entityDB.setIdDurabilidade(input.getIdDurabilidade());
        entityDB.setDescricao(input.getDescricao());
    }
}