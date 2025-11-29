package com.rpgeuphoriaapi.model.service;

import com.rpgeuphoriaapi.model.domain.dto.ParametroDTO;
import com.rpgeuphoriaapi.model.domain.filter.ParametroFilter;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;
import java.util.Optional;

public interface ParametroService {
    
    ParametroDTO create(ParametroDTO request);
    
    ParametroDTO update(Long id, ParametroDTO request);
    
    Optional<ParametroDTO> findById(Long id);
    
    List<ParametroDTO> findAll();
    
    Page<ParametroDTO> search(ParametroFilter filters, Pageable pageable);
    
    void delete(Long id);
}
