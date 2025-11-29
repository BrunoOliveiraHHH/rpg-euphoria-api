package com.rpgeuphoriaapi.model.mapper;

import com.rpgeuphoriaapi.model.domain.dto.ArmaduraDTO;
import com.rpgeuphoriaapi.model.entity.Armadura;
import com.rpgeuphoriaapi.model.mapper.GenericMapper;
import org.springframework.stereotype.Component;

@Component
public class ArmaduraMapper implements GenericMapper<ArmaduraDTO, Armadura> {

    @Override
    public ArmaduraDTO toDTO(Armadura entity) {
        if(entity == null) return null;

        return new ArmaduraDTO(
                entity.getIdArmadura(),
                entity.getNome(),
                entity.getTipo() != null ? entity.getTipo().getIdTipoArmadura() : null,
                entity.getCusto(),
                entity.getMoeda() != null ? entity.getMoeda().getIdMoeda() : null,
                entity.getCa(),
                entity.getFurtv(),
                entity.getForca(),
                entity.getPeso(),
                entity.getDurabilidade() != null ? entity.getDurabilidade().getIdDurabilidade() : null,
                entity.getObservacao()
        );
    }

    @Override
    public Armadura toEntity(ArmaduraDTO dto) {
        if(dto == null) return null;

        Armadura entity = new Armadura();

        entity.setIdArmadura(dto.idArmadura());
        entity.setNome(dto.nome());
        entity.setCusto(dto.custo());
        entity.setCa(dto.ca());
        entity.setFurtv(dto.furtv());
        entity.setForca(dto.forca());
        entity.setPeso(dto.peso());
        entity.setObservacao(dto.observacao());

        return entity;
    }

    @Override
    public void updateEntity(Armadura entityDB, Armadura input) {
        if(entityDB == null || input == null) return;

        entityDB.setIdArmadura(input.getIdArmadura());
        entityDB.setNome(input.getNome());
        entityDB.setCusto(input.getCusto());
        entityDB.setCa(input.getCa());
        entityDB.setFurtv(input.getFurtv());
        entityDB.setForca(input.getForca());
        entityDB.setPeso(input.getPeso());
        entityDB.setObservacao(input.getObservacao());
    }
}