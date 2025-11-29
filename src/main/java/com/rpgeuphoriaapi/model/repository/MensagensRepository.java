package com.rpgeuphoriaapi.model.repository;

import com.rpgeuphoriaapi.model.entity.Mensagens;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

@Repository
public interface MensagensRepository extends JpaRepository<Mensagens, Long>, 
                                                   JpaSpecificationExecutor<Mensagens> {
}
