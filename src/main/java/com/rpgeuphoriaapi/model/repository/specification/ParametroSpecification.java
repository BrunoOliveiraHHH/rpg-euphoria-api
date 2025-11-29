package com.rpgeuphoriaapi.model.repository.specification;

import com.rpgeuphoriaapi.model.entity.Parametro;
import com.rpgeuphoriaapi.model.domain.filter.ParametroFilter;
import org.springframework.data.jpa.domain.Specification;
import jakarta.persistence.criteria.Predicate;
import java.util.ArrayList;
import java.util.List;

public class ParametroSpecification {

    public static Specification<Parametro> withFilters(ParametroFilter filters) {
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (filters != null) {
                // Filtro para idParametro
                if (filters.getIdParametro() != null) {
                    predicates.add(cb.equal(root.get("idParametro"), filters.getIdParametro()));
                }
                // Filtro para nomParametro (busca parcial)
                if (filters.getNomParametro() != null && !filters.getNomParametro().isEmpty()) {
                    predicates.add(cb.like(cb.lower(root.get("nomParametro")), "%" + filters.getNomParametro().toLowerCase() + "%"));
                }
                // Filtro para desParametro (busca parcial)
                if (filters.getDesParametro() != null && !filters.getDesParametro().isEmpty()) {
                    predicates.add(cb.like(cb.lower(root.get("desParametro")), "%" + filters.getDesParametro().toLowerCase() + "%"));
                }
                // Filtro de range para datAtualizacao
                if (filters.getDatAtualizacaoInicio() != null) {
                    predicates.add(cb.greaterThanOrEqualTo(root.get("datAtualizacao"), filters.getDatAtualizacaoInicio()));
                }
                if (filters.getDatAtualizacaoFim() != null) {
                    predicates.add(cb.lessThanOrEqualTo(root.get("datAtualizacao"), filters.getDatAtualizacaoFim()));
                }
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}