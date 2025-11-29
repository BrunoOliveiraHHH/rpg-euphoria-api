package com.rpgeuphoriaapi.model.service;

import com.rpgeuphoriaapi.model.domain.dto.ArmaduraDTO;
import com.rpgeuphoriaapi.model.domain.filter.ArmaduraFilter;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;
import java.util.Optional;

public interface ArmaduraService {
    
    ArmaduraDTO create(ArmaduraDTO request);
    
    ArmaduraDTO update(Long id, ArmaduraDTO request);
    
    Optional<ArmaduraDTO> findById(Long id);
    
    List<ArmaduraDTO> findAll();
    
    Page<ArmaduraDTO> search(ArmaduraFilter filters, Pageable pageable);
    
    void delete(Long id);
}
