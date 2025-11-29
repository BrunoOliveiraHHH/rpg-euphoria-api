package com.rpgeuphoriaapi.model.mapper;

import java.util.List;

public interface GenericMapper<D, E>{

    D toDTO(E entity);

    E toEntity(D dto);

    void updateEntity(E entityDB, E input);
}
