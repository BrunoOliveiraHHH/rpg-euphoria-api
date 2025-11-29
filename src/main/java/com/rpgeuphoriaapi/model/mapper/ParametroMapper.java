package com.rpgeuphoriaapi.model.mapper;

import com.rpgeuphoriaapi.model.domain.dto.ParametroDTO;
import com.rpgeuphoriaapi.model.entity.Parametro;
import com.rpgeuphoriaapi.model.mapper.GenericMapper;
import java.time.LocalDateTime;
import org.springframework.stereotype.Component;

@Component
public class ParametroMapper implements GenericMapper<ParametroDTO, Parametro> {

    @Override
    public ParametroDTO toDTO(Parametro entity) {
        if(entity == null) return null;

        return new ParametroDTO(
                entity.getIdParametro(),
                entity.getNomParametro(),
                entity.getDesParametro(),
                entity.getDatAtualizacao()
        );
    }

    @Override
    public Parametro toEntity(ParametroDTO dto) {
        if(dto == null) return null;

        Parametro entity = new Parametro();

        entity.setIdParametro(dto.idParametro());
        entity.setNomParametro(dto.nomParametro());
        entity.setDesParametro(dto.desParametro());
        entity.setDatAtualizacao(dto.datAtualizacao());

        return entity;
    }

    @Override
    public void updateEntity(Parametro entityDB, Parametro input) {
        if(entityDB == null || input == null) return;

        entityDB.setIdParametro(input.getIdParametro());
        entityDB.setNomParametro(input.getNomParametro());
        entityDB.setDesParametro(input.getDesParametro());
        entityDB.setDatAtualizacao(input.getDatAtualizacao());
    }
}