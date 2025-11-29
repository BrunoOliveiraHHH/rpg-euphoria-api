package com.rpgeuphoriaapi.model.repository;

import com.rpgeuphoriaapi.model.entity.Magia;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface MagiaRepository extends JpaRepository<Magia, Long>, 
                                                   JpaSpecificationExecutor<Magia> {
}
