package com.rpgeuphoriaapi.model.service;

import com.rpgeuphoriaapi.model.domain.dto.ItemDTO;
import com.rpgeuphoriaapi.model.domain.filter.ItemFilter;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.util.List;
import java.util.Optional;

public interface ItemService {
    
    ItemDTO create(ItemDTO request);
    
    ItemDTO update(Long id, ItemDTO request);
    
    Optional<ItemDTO> findById(Long id);
    
    List<ItemDTO> findAll();
    
    Page<ItemDTO> search(ItemFilter filters, Pageable pageable);
    
    void delete(Long id);
}
