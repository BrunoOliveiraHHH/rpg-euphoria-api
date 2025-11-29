package com.rpgeuphoriaapi.model.repository.specification;

import com.rpgeuphoriaapi.model.entity.Veiculo;
import com.rpgeuphoriaapi.model.domain.filter.VeiculoFilter;
import org.springframework.data.jpa.domain.Specification;
import jakarta.persistence.criteria.Predicate;
import java.util.ArrayList;
import java.util.List;

public class VeiculoSpecification {

    public static Specification<Veiculo> withFilters(VeiculoFilter filters) {
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (filters != null) {
                // Filtro para idVeiculo
                if (filters.getIdVeiculo() != null) {
                    predicates.add(cb.equal(root.get("idVeiculo"), filters.getIdVeiculo()));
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
                // Filtro para velocidade (busca parcial)
                if (filters.getVelocidade() != null && !filters.getVelocidade().isEmpty()) {
                    predicates.add(cb.like(cb.lower(root.get("velocidade")), "%" + filters.getVelocidade().toLowerCase() + "%"));
                }
                // Filtro para durabilidade
                if (filters.getDurabilidade() != null) {
                    predicates.add(cb.equal(root.get("durabilidade"), filters.getDurabilidade()));
                }
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}