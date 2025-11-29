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
@Schema(description = "Filtro para busca de magias")
public class MagiaFilter {

    @Schema(description = "idMagia")
    private Long idMagia;

    @Schema(description = "nome (busca parcial)")
    private String nome;

    @Schema(description = "nivel")
    private Integer nivel;

    @Schema(description = "escola")
    private Integer escola;

    @Schema(description = "duracao (busca parcial)")
    private String duracao;

    @Schema(description = "alcance (busca parcial)")
    private String alcance;

    @Schema(description = "tempodeconjuracao (busca parcial)")
    private String tempodeconjuracao;

    @Schema(description = "componentes (busca parcial)")
    private String componentes;

    @Schema(description = "descricao (busca parcial)")
    private String descricao;

}