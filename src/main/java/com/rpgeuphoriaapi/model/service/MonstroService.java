package com.rpgeuphoriaapi.model.service;

import com.rpgeuphoriaapi.model.domain.dto.MonstroDTO;
import com.rpgeuphoriaapi.model.domain.filter.MonstroFilter;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;
import java.util.Optional;

public interface MonstroService {
    
    MonstroDTO create(MonstroDTO request);
    
    MonstroDTO update(Long id, MonstroDTO request);
    
    Optional<MonstroDTO> findById(Long id);
    
    List<MonstroDTO> findAll();
    
    Page<MonstroDTO> search(MonstroFilter filters, Pageable pageable);
    
    void delete(Long id);
}
