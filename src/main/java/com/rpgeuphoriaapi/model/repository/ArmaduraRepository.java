package com.rpgeuphoriaapi.model.repository;

import com.rpgeuphoriaapi.model.entity.Armadura;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface ArmaduraRepository extends JpaRepository<Armadura, Long>, 
                                                   JpaSpecificationExecutor<Armadura> {
}
