package com.rpgeuphoriaapi.model.service;

import com.rpgeuphoriaapi.model.domain.dto.MoedaDTO;
import com.rpgeuphoriaapi.model.domain.filter.MoedaFilter;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;
import java.util.Optional;

public interface MoedaService {
    
    MoedaDTO create(MoedaDTO request);
    
    MoedaDTO update(Long id, MoedaDTO request);
    
    Optional<MoedaDTO> findById(Long id);
    
    List<MoedaDTO> findAll();
    
    Page<MoedaDTO> search(MoedaFilter filters, Pageable pageable);
    
    void delete(Long id);
}
