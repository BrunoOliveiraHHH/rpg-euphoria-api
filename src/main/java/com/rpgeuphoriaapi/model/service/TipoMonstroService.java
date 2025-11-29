package com.rpgeuphoriaapi.model.service;

import com.rpgeuphoriaapi.model.domain.dto.TipoMonstroDTO;
import com.rpgeuphoriaapi.model.domain.filter.TipoMonstroFilter;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;
import java.util.Optional;

public interface TipoMonstroService {
    
    TipoMonstroDTO create(TipoMonstroDTO request);
    
    TipoMonstroDTO update(Long id, TipoMonstroDTO request);
    
    Optional<TipoMonstroDTO> findById(Long id);
    
    List<TipoMonstroDTO> findAll();
    
    Page<TipoMonstroDTO> search(TipoMonstroFilter filters, Pageable pageable);
    
    void delete(Long id);
}
