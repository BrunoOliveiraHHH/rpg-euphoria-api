package com.rpgeuphoriaapi.model.repository.specification;

import com.rpgeuphoriaapi.model.entity.Armadura;
import com.rpgeuphoriaapi.model.domain.filter.ArmaduraFilter;
import org.springframework.data.jpa.domain.Specification;
import jakarta.persistence.criteria.Predicate;
import java.util.ArrayList;
import java.util.List;

public class ArmaduraSpecification {

    public static Specification<Armadura> withFilters(ArmaduraFilter filters) {
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (filters != null) {
                // Filtro para idArmadura
                if (filters.getIdArmadura() != null) {
                    predicates.add(cb.equal(root.get("idArmadura"), filters.getIdArmadura()));
                }
                // Filtro para nome (busca parcial)
                if (filters.getNome() != null && !filters.getNome().isEmpty()) {
                    predicates.add(cb.like(cb.lower(root.get("nome")), "%" + filters.getNome().toLowerCase() + "%"));
                }
                // Filtro para tipo
                if (filters.getTipo() != null) {
                    predicates.add(cb.equal(root.get("tipo"), filters.getTipo()));
                }
                // Filtro para custo
                if (filters.getCusto() != null) {
                    predicates.add(cb.equal(root.get("custo"), filters.getCusto()));
                }
                // Filtro para moeda
                if (filters.getMoeda() != null) {
                    predicates.add(cb.equal(root.get("moeda"), filters.getMoeda()));
                }
                // Filtro para ca (busca parcial)
                if (filters.getCa() != null && !filters.getCa().isEmpty()) {
                    predicates.add(cb.like(cb.lower(root.get("ca")), "%" + filters.getCa().toLowerCase() + "%"));
                }
                // Filtro para furtv (busca parcial)
                if (filters.getFurtv() != null && !filters.getFurtv().isEmpty()) {
                    predicates.add(cb.like(cb.lower(root.get("furtv")), "%" + filters.getFurtv().toLowerCase() + "%"));
                }
                // Filtro para forca (busca parcial)
                if (filters.getForca() != null && !filters.getForca().isEmpty()) {
                    predicates.add(cb.like(cb.lower(root.get("forca")), "%" + filters.getForca().toLowerCase() + "%"));
                }
                // Filtro para peso (busca parcial)
                if (filters.getPeso() != null && !filters.getPeso().isEmpty()) {
                    predicates.add(cb.like(cb.lower(root.get("peso")), "%" + filters.getPeso().toLowerCase() + "%"));
                }
                // Filtro para durabilidade
                if (filters.getDurabilidade() != null) {
                    predicates.add(cb.equal(root.get("durabilidade"), filters.getDurabilidade()));
                }
                // Filtro para observacao (busca parcial)
                if (filters.getObservacao() != null && !filters.getObservacao().isEmpty()) {
                    predicates.add(cb.like(cb.lower(root.get("observacao")), "%" + filters.getObservacao().toLowerCase() + "%"));
                }
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}