package com.rpgeuphoriaapi.model.repository.specification;

import com.rpgeuphoriaapi.model.entity.Magia;
import com.rpgeuphoriaapi.model.domain.filter.MagiaFilter;
import org.springframework.data.jpa.domain.Specification;
import jakarta.persistence.criteria.Predicate;
import java.util.ArrayList;
import java.util.List;

public class MagiaSpecification {

    public static Specification<Magia> withFilters(MagiaFilter filters) {
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (filters != null) {
                // Filtro para idMagia
                if (filters.getIdMagia() != null) {
                    predicates.add(cb.equal(root.get("idMagia"), filters.getIdMagia()));
                }
                // Filtro para nome (busca parcial)
                if (filters.getNome() != null && !filters.getNome().isEmpty()) {
                    predicates.add(cb.like(cb.lower(root.get("nome")), "%" + filters.getNome().toLowerCase() + "%"));
                }
                // Filtro para nivel
                if (filters.getNivel() != null) {
                    predicates.add(cb.equal(root.get("nivel"), filters.getNivel()));
                }
                // Filtro para escola
                if (filters.getEscola() != null) {
                    predicates.add(cb.equal(root.get("escola"), filters.getEscola()));
                }
                // Filtro para duracao (busca parcial)
                if (filters.getDuracao() != null && !filters.getDuracao().isEmpty()) {
                    predicates.add(cb.like(cb.lower(root.get("duracao")), "%" + filters.getDuracao().toLowerCase() + "%"));
                }
                // Filtro para alcance (busca parcial)
                if (filters.getAlcance() != null && !filters.getAlcance().isEmpty()) {
                    predicates.add(cb.like(cb.lower(root.get("alcance")), "%" + filters.getAlcance().toLowerCase() + "%"));
                }
                // Filtro para tempodeconjuracao (busca parcial)
                if (filters.getTempodeconjuracao() != null && !filters.getTempodeconjuracao().isEmpty()) {
                    predicates.add(cb.like(cb.lower(root.get("tempodeconjuracao")), "%" + filters.getTempodeconjuracao().toLowerCase() + "%"));
                }
                // Filtro para componentes (busca parcial)
                if (filters.getComponentes() != null && !filters.getComponentes().isEmpty()) {
                    predicates.add(cb.like(cb.lower(root.get("componentes")), "%" + filters.getComponentes().toLowerCase() + "%"));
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