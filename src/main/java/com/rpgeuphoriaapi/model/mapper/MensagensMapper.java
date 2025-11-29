package com.rpgeuphoriaapi.model.mapper;

import com.rpgeuphoriaapi.model.domain.dto.MensagensDTO;
import com.rpgeuphoriaapi.model.entity.Mensagens;
import com.rpgeuphoriaapi.model.mapper.GenericMapper;
import java.time.LocalDateTime;
import org.springframework.stereotype.Component;

@Component
public class MensagensMapper implements GenericMapper<MensagensDTO, Mensagens> {

    @Override
    public MensagensDTO toDTO(Mensagens entity) {
        if(entity == null) return null;

        return new MensagensDTO(
                entity.getCodMsg(),
                entity.getDesMsg(),
                entity.getDatInsercao()
        );
    }

    @Override
    public Mensagens toEntity(MensagensDTO dto) {
        if(dto == null) return null;

        Mensagens entity = new Mensagens();

        entity.setCodMsg(dto.codMsg());
        entity.setDesMsg(dto.desMsg());
        entity.setDatInsercao(dto.datInsercao());

        return entity;
    }

    @Override
    public void updateEntity(Mensagens entityDB, Mensagens input) {
        if(entityDB == null || input == null) return;

        entityDB.setCodMsg(input.getCodMsg());
        entityDB.setDesMsg(input.getDesMsg());
        entityDB.setDatInsercao(input.getDatInsercao());
    }
}