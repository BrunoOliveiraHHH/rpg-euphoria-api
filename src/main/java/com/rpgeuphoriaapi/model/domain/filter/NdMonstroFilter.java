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
@Schema(description = "Filtro para busca de ndmonstros")
public class NdMonstroFilter {

    @Schema(description = "idNdMonstro")
    private Long idNdMonstro;

    @Schema(description = "nd (busca parcial)")
    private String nd;

    @Schema(description = "bp (busca parcial)")
    private String bp;

    @Schema(description = "xp (busca parcial)")
    private String xp;

}