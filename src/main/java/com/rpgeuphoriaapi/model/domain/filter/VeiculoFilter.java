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
@Schema(description = "Filtro para busca de veiculos")
public class VeiculoFilter {

    @Schema(description = "idVeiculo")
    private Long idVeiculo;

    @Schema(description = "nome (busca parcial)")
    private String nome;

    @Schema(description = "tipo")
    private Integer tipo;

    @Schema(description = "custo")
    private Integer custo;

    @Schema(description = "moeda")
    private Integer moeda;

    @Schema(description = "velocidade (busca parcial)")
    private String velocidade;

    @Schema(description = "durabilidade")
    private Integer durabilidade;

}