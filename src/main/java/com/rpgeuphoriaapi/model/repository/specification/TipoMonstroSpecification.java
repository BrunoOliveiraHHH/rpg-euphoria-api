package com.rpgeuphoriaapi.model.repository.specification;

import com.rpgeuphoriaapi.model.entity.TipoMonstro;
import com.rpgeuphoriaapi.model.domain.filter.TipoMonstroFilter;
import org.springframework.data.jpa.domain.Specification;
import jakarta.persistence.criteria.Predicate;
import java.util.ArrayList;
import java.util.List;

public class TipoMonstroSpecification {

    public static Specification<TipoMonstro> withFilters(TipoMonstroFilter filters) {
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (filters != null) {
                // Filtro para idTipoMonstro
                if (filters.getIdTipoMonstro() != null) {
                    predicates.add(cb.equal(root.get("idTipoMonstro"), filters.getIdTipoMonstro()));
                }
                // Filtro para nome (busca parcial)
                if (filters.getNome() != null && !filters.getNome().isEmpty()) {
                    predicates.add(cb.like(cb.lower(root.get("nome")), "%" + filters.getNome().toLowerCase() + "%"));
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