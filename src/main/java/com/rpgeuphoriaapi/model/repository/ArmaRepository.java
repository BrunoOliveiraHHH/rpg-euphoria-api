package com.rpgeuphoriaapi.model.repository;

import com.rpgeuphoriaapi.model.entity.Arma;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface ArmaRepository extends JpaRepository<Arma, Long>, 
                                                   JpaSpecificationExecutor<Arma> {
}
