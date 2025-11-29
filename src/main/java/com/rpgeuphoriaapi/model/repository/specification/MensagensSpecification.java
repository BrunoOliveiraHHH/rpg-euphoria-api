package com.rpgeuphoriaapi.model.repository.specification;

import com.rpgeuphoriaapi.model.entity.Mensagens;
import com.rpgeuphoriaapi.model.domain.filter.MensagensFilter;
import org.springframework.data.jpa.domain.Specification;
import jakarta.persistence.criteria.Predicate;
import java.util.ArrayList;
import java.util.List;

public class MensagensSpecification {

    public static Specification<Mensagens> withFilters(MensagensFilter filters) {
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (filters != null) {
                // Filtro para codMsg
                if (filters.getCodMsg() != null) {
                    predicates.add(cb.equal(root.get("codMsg"), filters.getCodMsg()));
                }
                // Filtro para desMsg (busca parcial)
                if (filters.getDesMsg() != null && !filters.getDesMsg().isEmpty()) {
                    predicates.add(cb.like(cb.lower(root.get("desMsg")), "%" + filters.getDesMsg().toLowerCase() + "%"));
                }
                // Filtro de range para datInsercao
                if (filters.getDatInsercaoInicio() != null) {
                    predicates.add(cb.greaterThanOrEqualTo(root.get("datInsercao"), filters.getDatInsercaoInicio()));
                }
                if (filters.getDatInsercaoFim() != null) {
                    predicates.add(cb.lessThanOrEqualTo(root.get("datInsercao"), filters.getDatInsercaoFim()));
                }
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}