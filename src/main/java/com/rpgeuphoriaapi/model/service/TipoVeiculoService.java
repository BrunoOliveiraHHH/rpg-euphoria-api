package com.rpgeuphoriaapi.model.service;

import com.rpgeuphoriaapi.model.domain.dto.TipoVeiculoDTO;
import com.rpgeuphoriaapi.model.domain.filter.TipoVeiculoFilter;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;
import java.util.Optional;

public interface TipoVeiculoService {
    
    TipoVeiculoDTO create(TipoVeiculoDTO request);
    
    TipoVeiculoDTO update(Long id, TipoVeiculoDTO request);
    
    Optional<TipoVeiculoDTO> findById(Long id);
    
    List<TipoVeiculoDTO> findAll();
    
    Page<TipoVeiculoDTO> search(TipoVeiculoFilter filters, Pageable pageable);
    
    void delete(Long id);
}
