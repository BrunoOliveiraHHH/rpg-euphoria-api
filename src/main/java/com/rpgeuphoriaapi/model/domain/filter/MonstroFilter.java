package com.rpgeuphoriaapi.model.domain.filter;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Filtro para busca de monstros")
public class MonstroFilter {

    @Schema(description = "idMonstro")
    private Long idMonstro;

    @Schema(description = "nome (busca parcial)")
    private String nome;

    @Schema(description = "tipo")
    private Integer tipo;

    @Schema(description = "tamanho (busca parcial)")
    private String tamanho;

    @Schema(description = "tendencia (busca parcial)")
    private String tendencia;

    @Schema(description = "hp (busca parcial)")
    private String hp;

    @Schema(description = "ca (busca parcial)")
    private String ca;

    @Schema(description = "deslocT (busca parcial)")
    private String deslocT;

    @Schema(description = "deslocE (busca parcial)")
    private String deslocE;

    @Schema(description = "deslocN (busca parcial)")
    private String deslocN;

    @Schema(description = "deslocV (busca parcial)")
    private String deslocV;

    @Schema(description = "deslocS (busca parcial)")
    private String deslocS;

    @Schema(description = "bp (busca parcial)")
    private String bp;

    @Schema(description = "stre (busca parcial)")
    private String stre;

    @Schema(description = "dex (busca parcial)")
    private String dex;

    @Schema(description = "con (busca parcial)")
    private String con;

    @Schema(description = "inte (busca parcial)")
    private String inte;

    @Schema(description = "wis (busca parcial)")
    private String wis;

    @Schema(description = "cha (busca parcial)")
    private String cha;

    @Schema(description = "nd (busca parcial)")
    private String nd;

    @Schema(description = "tracos (busca parcial)")
    private String tracos;

    @Schema(description = "pericias (busca parcial)")
    private String pericias;

    @Schema(description = "caracteristicas (busca parcial)")
    private String caracteristicas;

    @Schema(description = "acoes (busca parcial)")
    private String acoes;

    @Schema(description = "acoeslendarias (busca parcial)")
    private String acoeslendarias;

}