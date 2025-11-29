package com.rpgeuphoriaapi.model.mapper;

import com.rpgeuphoriaapi.model.domain.dto.TipoVeiculoDTO;
import com.rpgeuphoriaapi.model.entity.TipoVeiculo;
import com.rpgeuphoriaapi.model.mapper.GenericMapper;
import org.springframework.stereotype.Component;

@Component
public class TipoVeiculoMapper implements GenericMapper<TipoVeiculoDTO, TipoVeiculo> {

    @Override
    public TipoVeiculoDTO toDTO(TipoVeiculo entity) {
        if(entity == null) return null;

        return new TipoVeiculoDTO(
                entity.getIdTipoVeiculo(),
                entity.getNome()
        );
    }

    @Override
    public TipoVeiculo toEntity(TipoVeiculoDTO dto) {
        if(dto == null) return null;

        TipoVeiculo entity = new TipoVeiculo();

        entity.setIdTipoVeiculo(dto.idTipoVeiculo());
        entity.setNome(dto.nome());

        return entity;
    }

    @Override
    public void updateEntity(TipoVeiculo entityDB, TipoVeiculo input) {
        if(entityDB == null || input == null) return;

        entityDB.setIdTipoVeiculo(input.getIdTipoVeiculo());
        entityDB.setNome(input.getNome());
    }
}