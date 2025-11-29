package com.rpgeuphoriaapi.model.repository.specification;

import com.rpgeuphoriaapi.model.entity.Arma;
import com.rpgeuphoriaapi.model.domain.filter.ArmaFilter;
import org.springframework.data.jpa.domain.Specification;
import jakarta.persistence.criteria.Predicate;
import java.util.ArrayList;
import java.util.List;

public class ArmaSpecification {

    public static Specification<Arma> withFilters(ArmaFilter filters) {
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (filters != null) {
                // Filtro para idArma
                if (filters.getIdArma() != null) {
                    predicates.add(cb.equal(root.get("idArma"), filters.getIdArma()));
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
                // Filtro para dano (busca parcial)
                if (filters.getDano() != null && !filters.getDano().isEmpty()) {
                    predicates.add(cb.like(cb.lower(root.get("dano")), "%" + filters.getDano().toLowerCase() + "%"));
                }
                // Filtro para tipoDeDano (busca parcial)
                if (filters.getTipoDeDano() != null && !filters.getTipoDeDano().isEmpty()) {
                    predicates.add(cb.like(cb.lower(root.get("tipoDeDano")), "%" + filters.getTipoDeDano().toLowerCase() + "%"));
                }
                // Filtro para peso (busca parcial)
                if (filters.getPeso() != null && !filters.getPeso().isEmpty()) {
                    predicates.add(cb.like(cb.lower(root.get("peso")), "%" + filters.getPeso().toLowerCase() + "%"));
                }
                // Filtro para propriedade (busca parcial)
                if (filters.getPropriedade() != null && !filters.getPropriedade().isEmpty()) {
                    predicates.add(cb.like(cb.lower(root.get("propriedade")), "%" + filters.getPropriedade().toLowerCase() + "%"));
                }
                // Filtro para durabilidade
                if (filters.getDurabilidade() != null) {
                    predicates.add(cb.equal(root.get("durabilidade"), filters.getDurabilidade()));
                }
                // Filtro para efeitos (busca parcial)
                if (filters.getEfeitos() != null && !filters.getEfeitos().isEmpty()) {
                    predicates.add(cb.like(cb.lower(root.get("efeitos")), "%" + filters.getEfeitos().toLowerCase() + "%"));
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