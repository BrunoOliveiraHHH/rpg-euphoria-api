package com.rpgeuphoriaapi.model.repository;

import com.rpgeuphoriaapi.model.entity.Moeda;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface MoedaRepository extends JpaRepository<Moeda, Long>, 
                                                   JpaSpecificationExecutor<Moeda> {
}
