package com.rpgeuphoriaapi.model.repository;

import com.rpgeuphoriaapi.model.entity.Monstro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface MonstroRepository extends JpaRepository<Monstro, Long>, 
                                                   JpaSpecificationExecutor<Monstro> {
}
