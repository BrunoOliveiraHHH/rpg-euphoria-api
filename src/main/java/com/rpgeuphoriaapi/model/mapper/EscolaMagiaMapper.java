package com.rpgeuphoriaapi.model.mapper;

import com.rpgeuphoriaapi.model.domain.dto.EscolaMagiaDTO;
import com.rpgeuphoriaapi.model.entity.EscolaMagia;
import com.rpgeuphoriaapi.model.mapper.GenericMapper;
import org.springframework.stereotype.Component;

@Component
public class EscolaMagiaMapper implements GenericMapper<EscolaMagiaDTO, EscolaMagia> {

    @Override
    public EscolaMagiaDTO toDTO(EscolaMagia entity) {
        if(entity == null) return null;

        return new EscolaMagiaDTO(
                entity.getIdEscola(),
                entity.getNome()
        );
    }

    @Override
    public EscolaMagia toEntity(EscolaMagiaDTO dto) {
        if(dto == null) return null;

        EscolaMagia entity = new EscolaMagia();

        entity.setIdEscola(dto.idEscola());
        entity.setNome(dto.nome());

        return entity;
    }

    @Override
    public void updateEntity(EscolaMagia entityDB, EscolaMagia input) {
        if(entityDB == null || input == null) return;

        entityDB.setIdEscola(input.getIdEscola());
        entityDB.setNome(input.getNome());
    }
}