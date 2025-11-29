package com.rpgeuphoriaapi.model.mapper;

import com.rpgeuphoriaapi.model.domain.dto.ItemDTO;
import com.rpgeuphoriaapi.model.entity.Item;
import com.rpgeuphoriaapi.model.mapper.GenericMapper;
import org.springframework.stereotype.Component;

@Component
public class ItemMapper implements GenericMapper<ItemDTO, Item> {

    @Override
    public ItemDTO toDTO(Item entity) {
        if(entity == null) return null;

        return new ItemDTO(
                entity.getIdItem(),
                entity.getNome(),
                entity.getCusto(),
                entity.getMoeda() != null ? entity.getMoeda().getIdMoeda() : null,
                entity.getPeso(),
                entity.getDurabilidade() != null ? entity.getDurabilidade().getIdDurabilidade() : null,
                entity.getDescricao()
        );
    }

    @Override
    public Item toEntity(ItemDTO dto) {
        if(dto == null) return null;

        Item entity = new Item();

        entity.setIdItem(dto.idItem());
        entity.setNome(dto.nome());
        entity.setCusto(dto.custo());
        entity.setPeso(dto.peso());
        entity.setDescricao(dto.descricao());

        return entity;
    }

    @Override
    public void updateEntity(Item entityDB, Item input) {
        if(entityDB == null || input == null) return;

        entityDB.setIdItem(input.getIdItem());
        entityDB.setNome(input.getNome());
        entityDB.setCusto(input.getCusto());
        entityDB.setPeso(input.getPeso());
        entityDB.setDescricao(input.getDescricao());
    }
}