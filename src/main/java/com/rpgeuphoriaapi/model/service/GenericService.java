package com.rpgeuphoriaapi.model.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.*;

public interface GenericService <D, F>{

    Optional<D> findById(Long id);

    List<D> findAll();

    D save(D dto);

    D update(D dto);

    void delete(Long id);

    Page<D> search(F filter, Pageable pageable);

}
