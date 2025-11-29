package com.rpgeuphoriaapi.model.repository.specification;

import com.rpgeuphoriaapi.model.entity.Item;
import com.rpgeuphoriaapi.model.domain.filter.ItemFilter;
import org.springframework.data.jpa.domain.Specification;
import jakarta.persistence.criteria.Predicate;
import java.util.ArrayList;
import java.util.List;

public class ItemSpecification {

    public static Specification<Item> withFilters(ItemFilter filters) {
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (filters != null) {
                // Filtro para idItem
                if (filters.getIdItem() != null) {
                    predicates.add(cb.equal(root.get("idItem"), filters.getIdItem()));
                }
                // Filtro para nome (busca parcial)
                if (filters.getNome() != null && !filters.getNome().isEmpty()) {
                    predicates.add(cb.like(cb.lower(root.get("nome")), "%" + filters.getNome().toLowerCase() + "%"));
                }
                // Filtro para custo
                if (filters.getCusto() != null) {
                    predicates.add(cb.equal(root.get("custo"), filters.getCusto()));
                }
                // Filtro para moeda
                if (filters.getMoeda() != null) {
                    predicates.add(cb.equal(root.get("moeda"), filters.getMoeda()));
                }
                // Filtro para peso (busca parcial)
                if (filters.getPeso() != null && !filters.getPeso().isEmpty()) {
                    predicates.add(cb.like(cb.lower(root.get("peso")), "%" + filters.getPeso().toLowerCase() + "%"));
                }
                // Filtro para durabilidade
                if (filters.getDurabilidade() != null) {
                    predicates.add(cb.equal(root.get("durabilidade"), filters.getDurabilidade()));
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