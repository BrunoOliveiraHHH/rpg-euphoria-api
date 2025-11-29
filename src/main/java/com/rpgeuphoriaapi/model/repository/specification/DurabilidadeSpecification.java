package com.rpgeuphoriaapi.model.repository.specification;

import com.rpgeuphoriaapi.model.entity.Durabilidade;
import com.rpgeuphoriaapi.model.domain.filter.DurabilidadeFilter;
import org.springframework.data.jpa.domain.Specification;
import jakarta.persistence.criteria.Predicate;
import java.util.ArrayList;
import java.util.List;

public class DurabilidadeSpecification {

    public static Specification<Durabilidade> withFilters(DurabilidadeFilter filters) {
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (filters != null) {
                // Filtro para idDurabilidade
                if (filters.getIdDurabilidade() != null) {
                    predicates.add(cb.equal(root.get("idDurabilidade"), filters.getIdDurabilidade()));
                }
                // Filtro para descricao (busca parcial)
                if (filters.getDescricao() != null && !filters.getDescricao().isEmpty()) {
                    predicates.add(cb.like(cb.lower(root.get("descricao")), "%" + filters.getDescricao().toLowerCase() + "%"));
                }
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}