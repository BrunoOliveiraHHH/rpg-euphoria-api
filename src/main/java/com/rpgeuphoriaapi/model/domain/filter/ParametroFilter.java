package com.rpgeuphoriaapi.model.domain.filter;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Filtro para busca de parametros")
public class ParametroFilter {

    @Schema(description = "idParametro")
    private Long idParametro;

    @Schema(description = "nomParametro (busca parcial)")
    private String nomParametro;

    @Schema(description = "desParametro (busca parcial)")
    private String desParametro;

    @Schema(description = "datAtualizacao início")
    private LocalDateTime datAtualizacaoInicio;

    @Schema(description = "datAtualizacao fim")
    private LocalDateTime datAtualizacaoFim;

}