package com.rpgeuphoriaapi.model.repository;

import com.rpgeuphoriaapi.model.entity.TipoVeiculo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface TipoVeiculoRepository extends JpaRepository<TipoVeiculo, Long>, 
                                                   JpaSpecificationExecutor<TipoVeiculo> {
}
