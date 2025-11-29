package com.rpgeuphoriaapi.model.service;

import com.rpgeuphoriaapi.model.domain.dto.ArmaDTO;
import com.rpgeuphoriaapi.model.domain.filter.ArmaFilter;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;
import java.util.Optional;

public interface ArmaService {
    
    ArmaDTO create(ArmaDTO request);
    
    ArmaDTO update(Long id, ArmaDTO request);
    
    Optional<ArmaDTO> findById(Long id);
    
    List<ArmaDTO> findAll();
    
    Page<ArmaDTO> search(ArmaFilter filters, Pageable pageable);
    
    void delete(Long id);
}
