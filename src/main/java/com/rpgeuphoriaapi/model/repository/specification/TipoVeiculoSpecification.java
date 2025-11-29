package com.rpgeuphoriaapi.model.repository.specification;

import com.rpgeuphoriaapi.model.entity.TipoVeiculo;
import com.rpgeuphoriaapi.model.domain.filter.TipoVeiculoFilter;
import org.springframework.data.jpa.domain.Specification;
import jakarta.persistence.criteria.Predicate;
import java.util.ArrayList;
import java.util.List;

public class TipoVeiculoSpecification {

    public static Specification<TipoVeiculo> withFilters(TipoVeiculoFilter filters) {
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (filters != null) {
                // Filtro para idTipoVeiculo
                if (filters.getIdTipoVeiculo() != null) {
                    predicates.add(cb.equal(root.get("idTipoVeiculo"), filters.getIdTipoVeiculo()));
                }
                // Filtro para nome (busca parcial)
                if (filters.getNome() != null && !filters.getNome().isEmpty()) {
                    predicates.add(cb.like(cb.lower(root.get("nome")), "%" + filters.getNome().toLowerCase() + "%"));
                }
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}