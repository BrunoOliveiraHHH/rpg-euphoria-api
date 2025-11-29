package com.rpgeuphoriaapi.model.repository;

import com.rpgeuphoriaapi.model.entity.EscolaMagia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface EscolaMagiaRepository extends JpaRepository<EscolaMagia, Long>, 
                                                   JpaSpecificationExecutor<EscolaMagia> {
}
