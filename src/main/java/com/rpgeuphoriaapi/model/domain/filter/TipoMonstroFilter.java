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
@Schema(description = "Filtro para busca de tipomonstros")
public class TipoMonstroFilter {

    @Schema(description = "idTipoMonstro")
    private Long idTipoMonstro;

    @Schema(description = "nome (busca parcial)")
    private String nome;

    @Schema(description = "descricao (busca parcial)")
    private String descricao;

}