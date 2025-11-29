package com.rpgeuphoriaapi.model.service;

import com.rpgeuphoriaapi.model.domain.dto.MagiaDTO;
import com.rpgeuphoriaapi.model.domain.filter.MagiaFilter;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;
import java.util.Optional;

public interface MagiaService {
    
    MagiaDTO create(MagiaDTO request);
    
    MagiaDTO update(Long id, MagiaDTO request);
    
    Optional<MagiaDTO> findById(Long id);
    
    List<MagiaDTO> findAll();
    
    Page<MagiaDTO> search(MagiaFilter filters, Pageable pageable);
    
    void delete(Long id);
}
