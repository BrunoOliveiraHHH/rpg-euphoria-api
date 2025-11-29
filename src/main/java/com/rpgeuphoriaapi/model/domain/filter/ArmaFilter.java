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
@Schema(description = "Filtro para busca de armas")
public class ArmaFilter {

    @Schema(description = "idArma")
    private Long idArma;

    @Schema(description = "nome (busca parcial)")
    private String nome;

    @Schema(description = "custo")
    private Integer custo;

    @Schema(description = "moeda")
    private Integer moeda;

    @Schema(description = "dano (busca parcial)")
    private String dano;

    @Schema(description = "tipoDeDano (busca parcial)")
    private String tipoDeDano;

    @Schema(description = "peso (busca parcial)")
    private String peso;

    @Schema(description = "propriedade (busca parcial)")
    private String propriedade;

    @Schema(description = "durabilidade")
    private Integer durabilidade;

    @Schema(description = "efeitos (busca parcial)")
    private String efeitos;

    @Schema(description = "observacao (busca parcial)")
    private String observacao;

}