package com.rpgeuphoriaapi.model.service;

import com.rpgeuphoriaapi.model.domain.dto.NdMonstroDTO;
import com.rpgeuphoriaapi.model.domain.filter.NdMonstroFilter;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;
import java.util.Optional;

public interface NdMonstroService {
    
    NdMonstroDTO create(NdMonstroDTO request);
    
    NdMonstroDTO update(Long id, NdMonstroDTO request);
    
    Optional<NdMonstroDTO> findById(Long id);
    
    List<NdMonstroDTO> findAll();
    
    Page<NdMonstroDTO> search(NdMonstroFilter filters, Pageable pageable);
    
    void delete(Long id);
}
