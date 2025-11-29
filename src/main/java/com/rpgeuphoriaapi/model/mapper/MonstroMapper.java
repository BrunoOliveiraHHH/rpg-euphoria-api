package com.rpgeuphoriaapi.model.mapper;

import com.rpgeuphoriaapi.model.domain.dto.MonstroDTO;
import com.rpgeuphoriaapi.model.entity.Monstro;
import com.rpgeuphoriaapi.model.mapper.GenericMapper;
import org.springframework.stereotype.Component;

@Component
public class MonstroMapper implements GenericMapper<MonstroDTO, Monstro> {

    @Override
    public MonstroDTO toDTO(Monstro entity) {
        if(entity == null) return null;

        return new MonstroDTO(
                entity.getIdMonstro(),
                entity.getNome(),
                entity.getTipo() != null ? entity.getTipo().getIdTipoMonstro() : null,
                entity.getTamanho(),
                entity.getTendencia(),
                entity.getHp(),
                entity.getCa(),
                entity.getDeslocT(),
                entity.getDeslocE(),
                entity.getDeslocN(),
                entity.getDeslocV(),
                entity.getDeslocS(),
                entity.getBp(),
                entity.getStre(),
                entity.getDex(),
                entity.getCon(),
                entity.getInte(),
                entity.getWis(),
                entity.getCha(),
                entity.getNd(),
                entity.getTracos(),
                entity.getPericias(),
                entity.getCaracteristicas(),
                entity.getAcoes(),
                entity.getAcoeslendarias()
        );
    }

    @Override
    public Monstro toEntity(MonstroDTO dto) {
        if(dto == null) return null;

        Monstro entity = new Monstro();

        entity.setIdMonstro(dto.idMonstro());
        entity.setNome(dto.nome());
        entity.setTamanho(dto.tamanho());
        entity.setTendencia(dto.tendencia());
        entity.setHp(dto.hp());
        entity.setCa(dto.ca());
        entity.setDeslocT(dto.deslocT());
        entity.setDeslocE(dto.deslocE());
        entity.setDeslocN(dto.deslocN());
        entity.setDeslocV(dto.deslocV());
        entity.setDeslocS(dto.deslocS());
        entity.setBp(dto.bp());
        entity.setStre(dto.stre());
        entity.setDex(dto.dex());
        entity.setCon(dto.con());
        entity.setInte(dto.inte());
        entity.setWis(dto.wis());
        entity.setCha(dto.cha());
        entity.setNd(dto.nd());
        entity.setTracos(dto.tracos());
        entity.setPericias(dto.pericias());
        entity.setCaracteristicas(dto.caracteristicas());
        entity.setAcoes(dto.acoes());
        entity.setAcoeslendarias(dto.acoeslendarias());

        return entity;
    }

    @Override
    public void updateEntity(Monstro entityDB, Monstro input) {
        if(entityDB == null || input == null) return;

        entityDB.setIdMonstro(input.getIdMonstro());
        entityDB.setNome(input.getNome());
        entityDB.setTamanho(input.getTamanho());
        entityDB.setTendencia(input.getTendencia());
        entityDB.setHp(input.getHp());
        entityDB.setCa(input.getCa());
        entityDB.setDeslocT(input.getDeslocT());
        entityDB.setDeslocE(input.getDeslocE());
        entityDB.setDeslocN(input.getDeslocN());
        entityDB.setDeslocV(input.getDeslocV());
        entityDB.setDeslocS(input.getDeslocS());
        entityDB.setBp(input.getBp());
        entityDB.setStre(input.getStre());
        entityDB.setDex(input.getDex());
        entityDB.setCon(input.getCon());
        entityDB.setInte(input.getInte());
        entityDB.setWis(input.getWis());
        entityDB.setCha(input.getCha());
        entityDB.setNd(input.getNd());
        entityDB.setTracos(input.getTracos());
        entityDB.setPericias(input.getPericias());
        entityDB.setCaracteristicas(input.getCaracteristicas());
        entityDB.setAcoes(input.getAcoes());
        entityDB.setAcoeslendarias(input.getAcoeslendarias());
    }
}