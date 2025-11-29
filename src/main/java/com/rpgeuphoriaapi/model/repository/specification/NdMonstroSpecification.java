package com.rpgeuphoriaapi.model.repository.specification;

import com.rpgeuphoriaapi.model.entity.NdMonstro;
import com.rpgeuphoriaapi.model.domain.filter.NdMonstroFilter;
import org.springframework.data.jpa.domain.Specification;
import jakarta.persistence.criteria.Predicate;
import java.util.ArrayList;
import java.util.List;

public class NdMonstroSpecification {

    public static Specification<NdMonstro> withFilters(NdMonstroFilter filters) {
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (filters != null) {
                // Filtro para idNdMonstro
                if (filters.getIdNdMonstro() != null) {
                    predicates.add(cb.equal(root.get("idNdMonstro"), filters.getIdNdMonstro()));
                }
                // Filtro para nd (busca parcial)
                if (filters.getNd() != null && !filters.getNd().isEmpty()) {
                    predicates.add(cb.like(cb.lower(root.get("nd")), "%" + filters.getNd().toLowerCase() + "%"));
                }
                // Filtro para bp (busca parcial)
                if (filters.getBp() != null && !filters.getBp().isEmpty()) {
                    predicates.add(cb.like(cb.lower(root.get("bp")), "%" + filters.getBp().toLowerCase() + "%"));
                }
                // Filtro para xp (busca parcial)
                if (filters.getXp() != null && !filters.getXp().isEmpty()) {
                    predicates.add(cb.like(cb.lower(root.get("xp")), "%" + filters.getXp().toLowerCase() + "%"));
                }
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}