package com.rpgeuphoriaapi.model.repository;

import com.rpgeuphoriaapi.model.entity.TipoArmadura;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface TipoArmaduraRepository extends JpaRepository<TipoArmadura, Long>, 
                                                   JpaSpecificationExecutor<TipoArmadura> {
}
