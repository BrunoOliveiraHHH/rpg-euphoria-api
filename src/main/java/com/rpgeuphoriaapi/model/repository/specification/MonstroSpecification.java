package com.rpgeuphoriaapi.model.repository.specification;

import com.rpgeuphoriaapi.model.entity.Monstro;
import com.rpgeuphoriaapi.model.domain.filter.MonstroFilter;
import org.springframework.data.jpa.domain.Specification;
import jakarta.persistence.criteria.Predicate;
import java.util.ArrayList;
import java.util.List;

public class MonstroSpecification {

    public static Specification<Monstro> withFilters(MonstroFilter filters) {
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();

            if (filters != null) {
                // Filtro para idMonstro
                if (filters.getIdMonstro() != null) {
                    predicates.add(cb.equal(root.get("idMonstro"), filters.getIdMonstro()));
                }
                // Filtro para nome (busca parcial)
                if (filters.getNome() != null && !filters.getNome().isEmpty()) {
                    predicates.add(cb.like(cb.lower(root.get("nome")), "%" + filters.getNome().toLowerCase() + "%"));
                }
                // Filtro para tipo
                if (filters.getTipo() != null) {
                    predicates.add(cb.equal(root.get("tipo"), filters.getTipo()));
                }
                // Filtro para tamanho (busca parcial)
                if (filters.getTamanho() != null && !filters.getTamanho().isEmpty()) {
                    predicates.add(cb.like(cb.lower(root.get("tamanho")), "%" + filters.getTamanho().toLowerCase() + "%"));
                }
                // Filtro para tendencia (busca parcial)
                if (filters.getTendencia() != null && !filters.getTendencia().isEmpty()) {
                    predicates.add(cb.like(cb.lower(root.get("tendencia")), "%" + filters.getTendencia().toLowerCase() + "%"));
                }
                // Filtro para hp (busca parcial)
                if (filters.getHp() != null && !filters.getHp().isEmpty()) {
                    predicates.add(cb.like(cb.lower(root.get("hp")), "%" + filters.getHp().toLowerCase() + "%"));
                }
                // Filtro para ca (busca parcial)
                if (filters.getCa() != null && !filters.getCa().isEmpty()) {
                    predicates.add(cb.like(cb.lower(root.get("ca")), "%" + filters.getCa().toLowerCase() + "%"));
                }
                // Filtro para deslocT (busca parcial)
                if (filters.getDeslocT() != null && !filters.getDeslocT().isEmpty()) {
                    predicates.add(cb.like(cb.lower(root.get("deslocT")), "%" + filters.getDeslocT().toLowerCase() + "%"));
                }
                // Filtro para deslocE (busca parcial)
                if (filters.getDeslocE() != null && !filters.getDeslocE().isEmpty()) {
                    predicates.add(cb.like(cb.lower(root.get("deslocE")), "%" + filters.getDeslocE().toLowerCase() + "%"));
                }
                // Filtro para deslocN (busca parcial)
                if (filters.getDeslocN() != null && !filters.getDeslocN().isEmpty()) {
                    predicates.add(cb.like(cb.lower(root.get("deslocN")), "%" + filters.getDeslocN().toLowerCase() + "%"));
                }
                // Filtro para deslocV (busca parcial)
                if (filters.getDeslocV() != null && !filters.getDeslocV().isEmpty()) {
                    predicates.add(cb.like(cb.lower(root.get("deslocV")), "%" + filters.getDeslocV().toLowerCase() + "%"));
                }
                // Filtro para deslocS (busca parcial)
                if (filters.getDeslocS() != null && !filters.getDeslocS().isEmpty()) {
                    predicates.add(cb.like(cb.lower(root.get("deslocS")), "%" + filters.getDeslocS().toLowerCase() + "%"));
                }
                // Filtro para bp (busca parcial)
                if (filters.getBp() != null && !filters.getBp().isEmpty()) {
                    predicates.add(cb.like(cb.lower(root.get("bp")), "%" + filters.getBp().toLowerCase() + "%"));
                }
                // Filtro para stre (busca parcial)
                if (filters.getStre() != null && !filters.getStre().isEmpty()) {
                    predicates.add(cb.like(cb.lower(root.get("stre")), "%" + filters.getStre().toLowerCase() + "%"));
                }
                // Filtro para dex (busca parcial)
                if (filters.getDex() != null && !filters.getDex().isEmpty()) {
                    predicates.add(cb.like(cb.lower(root.get("dex")), "%" + filters.getDex().toLowerCase() + "%"));
                }
                // Filtro para con (busca parcial)
                if (filters.getCon() != null && !filters.getCon().isEmpty()) {
                    predicates.add(cb.like(cb.lower(root.get("con")), "%" + filters.getCon().toLowerCase() + "%"));
                }
                // Filtro para inte (busca parcial)
                if (filters.getInte() != null && !filters.getInte().isEmpty()) {
                    predicates.add(cb.like(cb.lower(root.get("inte")), "%" + filters.getInte().toLowerCase() + "%"));
                }
                // Filtro para wis (busca parcial)
                if (filters.getWis() != null && !filters.getWis().isEmpty()) {
                    predicates.add(cb.like(cb.lower(root.get("wis")), "%" + filters.getWis().toLowerCase() + "%"));
                }
                // Filtro para cha (busca parcial)
                if (filters.getCha() != null && !filters.getCha().isEmpty()) {
                    predicates.add(cb.like(cb.lower(root.get("cha")), "%" + filters.getCha().toLowerCase() + "%"));
                }
                // Filtro para nd (busca parcial)
                if (filters.getNd() != null && !filters.getNd().isEmpty()) {
                    predicates.add(cb.like(cb.lower(root.get("nd")), "%" + filters.getNd().toLowerCase() + "%"));
                }
                // Filtro para tracos (busca parcial)
                if (filters.getTracos() != null && !filters.getTracos().isEmpty()) {
                    predicates.add(cb.like(cb.lower(root.get("tracos")), "%" + filters.getTracos().toLowerCase() + "%"));
                }
                // Filtro para pericias (busca parcial)
                if (filters.getPericias() != null && !filters.getPericias().isEmpty()) {
                    predicates.add(cb.like(cb.lower(root.get("pericias")), "%" + filters.getPericias().toLowerCase() + "%"));
                }
                // Filtro para caracteristicas (busca parcial)
                if (filters.getCaracteristicas() != null && !filters.getCaracteristicas().isEmpty()) {
                    predicates.add(cb.like(cb.lower(root.get("caracteristicas")), "%" + filters.getCaracteristicas().toLowerCase() + "%"));
                }
                // Filtro para acoes (busca parcial)
                if (filters.getAcoes() != null && !filters.getAcoes().isEmpty()) {
                    predicates.add(cb.like(cb.lower(root.get("acoes")), "%" + filters.getAcoes().toLowerCase() + "%"));
                }
                // Filtro para acoeslendarias (busca parcial)
                if (filters.getAcoeslendarias() != null && !filters.getAcoeslendarias().isEmpty()) {
                    predicates.add(cb.like(cb.lower(root.get("acoeslendarias")), "%" + filters.getAcoeslendarias().toLowerCase() + "%"));
                }
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}