package com.rpgeuphoriaapi.model.repository;

import com.rpgeuphoriaapi.model.entity.NdMonstro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface NdMonstroRepository extends JpaRepository<NdMonstro, Long>, 
                                                   JpaSpecificationExecutor<NdMonstro> {
}
