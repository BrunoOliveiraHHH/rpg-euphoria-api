package com.rpgeuphoriaapi.model.service;

import com.rpgeuphoriaapi.model.domain.dto.MensagensDTO;
import com.rpgeuphoriaapi.model.domain.filter.MensagensFilter;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;
import java.util.Optional;

public interface MensagensService {
    
    MensagensDTO create(MensagensDTO request);
    
    MensagensDTO update(Long id, MensagensDTO request);
    
    Optional<MensagensDTO> findById(Long id);
    
    List<MensagensDTO> findAll();
    
    Page<MensagensDTO> search(MensagensFilter filters, Pageable pageable);
    
    void delete(Long id);
}
