package com.rpgeuphoriaapi.model.repository;

import com.rpgeuphoriaapi.model.entity.Durabilidade;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface DurabilidadeRepository extends JpaRepository<Durabilidade, Long>, 
                                                   JpaSpecificationExecutor<Durabilidade> {
}
