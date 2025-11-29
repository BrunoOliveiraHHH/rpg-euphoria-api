package com.rpgeuphoriaapi.model.service;

import com.rpgeuphoriaapi.model.domain.dto.VeiculoDTO;
import com.rpgeuphoriaapi.model.domain.filter.VeiculoFilter;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;
import java.util.Optional;

public interface VeiculoService {
    
    VeiculoDTO create(VeiculoDTO request);
    
    VeiculoDTO update(Long id, VeiculoDTO request);
    
    Optional<VeiculoDTO> findById(Long id);
    
    List<VeiculoDTO> findAll();
    
    Page<VeiculoDTO> search(VeiculoFilter filters, Pageable pageable);
    
    void delete(Long id);
}
