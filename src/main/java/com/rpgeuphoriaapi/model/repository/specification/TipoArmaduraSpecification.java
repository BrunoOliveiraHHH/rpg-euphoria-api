package com.rpgeuphoriaapi.model.repository.specification;

import com.rpgeuphoriaapi.model.entity.TipoArmadura;
import com.rpgeuphoriaapi.model.domain.filter.TipoArmaduraFilter;
import org.springframework.data.jpa.domain.Specification;
import jakarta.persistence.criteria.Predicate;
import java.util.ArrayList;
import java.util.List;

public class TipoArmaduraSpecification {

    public static Specification<TipoArmadura> withFilters(TipoArmaduraFilter filters) {
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (filters != null) {
                // Filtro para idTipoArmadura
                if (filters.getIdTipoArmadura() != null) {
                    predicates.add(cb.equal(root.get("idTipoArmadura"), filters.getIdTipoArmadura()));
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