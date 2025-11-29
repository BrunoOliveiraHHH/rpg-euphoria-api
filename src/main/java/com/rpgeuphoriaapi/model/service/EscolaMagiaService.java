package com.rpgeuphoriaapi.model.service;

import com.rpgeuphoriaapi.model.domain.dto.EscolaMagiaDTO;
import com.rpgeuphoriaapi.model.domain.filter.EscolaMagiaFilter;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;
import java.util.Optional;

public interface EscolaMagiaService {
    
    EscolaMagiaDTO create(EscolaMagiaDTO request);
    
    EscolaMagiaDTO update(Long id, EscolaMagiaDTO request);
    
    Optional<EscolaMagiaDTO> findById(Long id);
    
    List<EscolaMagiaDTO> findAll();
    
    Page<EscolaMagiaDTO> search(EscolaMagiaFilter filters, Pageable pageable);
    
    void delete(Long id);
}
