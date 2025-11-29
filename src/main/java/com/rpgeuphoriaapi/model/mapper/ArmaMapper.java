package com.rpgeuphoriaapi.model.mapper;

import com.rpgeuphoriaapi.model.domain.dto.ArmaDTO;
import com.rpgeuphoriaapi.model.entity.Arma;
import com.rpgeuphoriaapi.model.mapper.GenericMapper;
import org.springframework.stereotype.Component;

@Component
public class ArmaMapper implements GenericMapper<ArmaDTO, Arma> {

    @Override
    public ArmaDTO toDTO(Arma entity) {
        if(entity == null) return null;

        return new ArmaDTO(
                entity.getIdArma(),
                entity.getNome(),
                entity.getCusto(),
                entity.getMoeda() != null ? entity.getMoeda().getIdMoeda() : null,
                entity.getDano(),
                entity.getTipoDeDano(),
                entity.getPeso(),
                entity.getPropriedade(),
                entity.getDurabilidade() != null ? entity.getDurabilidade().getIdDurabilidade() : null,
                entity.getEfeitos(),
                entity.getObservacao()
        );
    }

    @Override
    public Arma toEntity(ArmaDTO dto) {
        if(dto == null) return null;

        Arma entity = new Arma();

        entity.setIdArma(dto.idArma());
        entity.setNome(dto.nome());
        entity.setCusto(dto.custo());
        entity.setDano(dto.dano());
        entity.setTipoDeDano(dto.tipoDeDano());
        entity.setPeso(dto.peso());
        entity.setPropriedade(dto.propriedade());
        entity.setEfeitos(dto.efeitos());
        entity.setObservacao(dto.observacao());

        return entity;
    }

    @Override
    public void updateEntity(Arma entityDB, Arma input) {
        if(entityDB == null || input == null) return;

        entityDB.setIdArma(input.getIdArma());
        entityDB.setNome(input.getNome());
        entityDB.setCusto(input.getCusto());
        entityDB.setDano(input.getDano());
        entityDB.setTipoDeDano(input.getTipoDeDano());
        entityDB.setPeso(input.getPeso());
        entityDB.setPropriedade(input.getPropriedade());
        entityDB.setEfeitos(input.getEfeitos());
        entityDB.setObservacao(input.getObservacao());
    }
}