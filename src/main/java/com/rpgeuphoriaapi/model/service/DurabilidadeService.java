package com.rpgeuphoriaapi.model.service;

import com.rpgeuphoriaapi.model.domain.dto.DurabilidadeDTO;
import com.rpgeuphoriaapi.model.domain.filter.DurabilidadeFilter;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;
import java.util.Optional;

public interface DurabilidadeService {
    
    DurabilidadeDTO create(DurabilidadeDTO request);
    
    DurabilidadeDTO update(Long id, DurabilidadeDTO request);
    
    Optional<DurabilidadeDTO> findById(Long id);
    
    List<DurabilidadeDTO> findAll();
    
    Page<DurabilidadeDTO> search(DurabilidadeFilter filters, Pageable pageable);
    
    void delete(Long id);
}
