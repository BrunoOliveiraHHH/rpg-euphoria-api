package com.rpgeuphoriaapi.model.service;

import com.rpgeuphoriaapi.model.domain.dto.TipoArmaduraDTO;
import com.rpgeuphoriaapi.model.domain.filter.TipoArmaduraFilter;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;
import java.util.Optional;

public interface TipoArmaduraService {
    
    TipoArmaduraDTO create(TipoArmaduraDTO request);
    
    TipoArmaduraDTO update(Long id, TipoArmaduraDTO request);
    
    Optional<TipoArmaduraDTO> findById(Long id);
    
    List<TipoArmaduraDTO> findAll();
    
    Page<TipoArmaduraDTO> search(TipoArmaduraFilter filters, Pageable pageable);
    
    void delete(Long id);
}
