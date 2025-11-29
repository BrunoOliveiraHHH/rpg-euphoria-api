package com.rpgeuphoriaapi.model.mapper;

import com.rpgeuphoriaapi.model.domain.dto.MagiaDTO;
import com.rpgeuphoriaapi.model.entity.Magia;
import com.rpgeuphoriaapi.model.mapper.GenericMapper;
import org.springframework.stereotype.Component;

@Component
public class MagiaMapper implements GenericMapper<MagiaDTO, Magia> {

    @Override
    public MagiaDTO toDTO(Magia entity) {
        if(entity == null) return null;

        return new MagiaDTO(
                entity.getIdMagia(),
                entity.getNome(),
                entity.getNivel(),
                entity.getEscola() != null ? entity.getEscola().getIdEscola() : null,
                entity.getDuracao(),
                entity.getAlcance(),
                entity.getTempodeconjuracao(),
                entity.getComponentes(),
                entity.getDescricao()
        );
    }

    @Override
    public Magia toEntity(MagiaDTO dto) {
        if(dto == null) return null;

        Magia entity = new Magia();

        entity.setIdMagia(dto.idMagia());
        entity.setNome(dto.nome());
        entity.setNivel(dto.nivel());
        entity.setDuracao(dto.duracao());
        entity.setAlcance(dto.alcance());
        entity.setTempodeconjuracao(dto.tempodeconjuracao());
        entity.setComponentes(dto.componentes());
        entity.setDescricao(dto.descricao());

        return entity;
    }

    @Override
    public void updateEntity(Magia entityDB, Magia input) {
        if(entityDB == null || input == null) return;

        entityDB.setIdMagia(input.getIdMagia());
        entityDB.setNome(input.getNome());
        entityDB.setNivel(input.getNivel());
        entityDB.setDuracao(input.getDuracao());
        entityDB.setAlcance(input.getAlcance());
        entityDB.setTempodeconjuracao(input.getTempodeconjuracao());
        entityDB.setComponentes(input.getComponentes());
        entityDB.setDescricao(input.getDescricao());
    }
}