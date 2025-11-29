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
@Schema(description = "Filtro para busca de armaduras")
public class ArmaduraFilter {

    @Schema(description = "idArmadura")
    private Long idArmadura;

    @Schema(description = "nome (busca parcial)")
    private String nome;

    @Schema(description = "tipo")
    private Integer tipo;

    @Schema(description = "custo")
    private Integer custo;

    @Schema(description = "moeda")
    private Integer moeda;

    @Schema(description = "ca (busca parcial)")
    private String ca;

    @Schema(description = "furtv (busca parcial)")
    private String furtv;

    @Schema(description = "forca (busca parcial)")
    private String forca;

    @Schema(description = "peso (busca parcial)")
    private String peso;

    @Schema(description = "durabilidade")
    private Integer durabilidade;

    @Schema(description = "observacao (busca parcial)")
    private String observacao;

}