package com.rpgeuphoriaapi.model.mapper;

import com.rpgeuphoriaapi.model.domain.dto.VeiculoDTO;
import com.rpgeuphoriaapi.model.entity.Veiculo;
import com.rpgeuphoriaapi.model.mapper.GenericMapper;
import org.springframework.stereotype.Component;

@Component
public class VeiculoMapper implements GenericMapper<VeiculoDTO, Veiculo> {

    @Override
    public VeiculoDTO toDTO(Veiculo entity) {
        if(entity == null) return null;

        return new VeiculoDTO(
                entity.getIdVeiculo(),
                entity.getNome(),
                entity.getTipo() != null ? entity.getTipo().getIdTipoVeiculo() : null,
                entity.getCusto(),
                entity.getMoeda() != null ? entity.getMoeda().getIdMoeda() : null,
                entity.getVelocidade(),
                entity.getDurabilidade() != null ? entity.getDurabilidade().getIdDurabilidade() : null
        );
    }

    @Override
    public Veiculo toEntity(VeiculoDTO dto) {
        if(dto == null) return null;

        Veiculo entity = new Veiculo();

        entity.setIdVeiculo(dto.idVeiculo());
        entity.setNome(dto.nome());
        entity.setCusto(dto.custo());
        entity.setVelocidade(dto.velocidade());

        return entity;
    }

    @Override
    public void updateEntity(Veiculo entityDB, Veiculo input) {
        if(entityDB == null || input == null) return;

        entityDB.setIdVeiculo(input.getIdVeiculo());
        entityDB.setNome(input.getNome());
        entityDB.setCusto(input.getCusto());
        entityDB.setVelocidade(input.getVelocidade());
    }
}