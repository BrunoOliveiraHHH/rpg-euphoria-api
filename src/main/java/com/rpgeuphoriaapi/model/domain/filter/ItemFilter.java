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
@Schema(description = "Filtro para busca de items")
public class ItemFilter {

    @Schema(description = "idItem")
    private Long idItem;

    @Schema(description = "nome (busca parcial)")
    private String nome;

    @Schema(description = "custo")
    private Integer custo;

    @Schema(description = "moeda")
    private Integer moeda;

    @Schema(description = "peso (busca parcial)")
    private String peso;

    @Schema(description = "durabilidade")
    private Integer durabilidade;

    @Schema(description = "descricao (busca parcial)")
    private String descricao;

}