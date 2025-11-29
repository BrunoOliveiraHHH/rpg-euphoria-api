package com.rpgeuphoriaapi.model.domain.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

@Schema(description = "DTO para Veiculo")
public record VeiculoDTO(
        @Schema(description = "idVeiculo")
        Long idVeiculo,
        @Schema(description = "nome")
        @NotNull(message = "Campo obrigatório")
        @Size(max = 255, message = "Tamanho máximo excedido")
        String nome,
        @Schema(description = "tipo")
        @NotNull(message = "Campo obrigatório")
        Long tipo,
        @Schema(description = "custo")
        @NotNull(message = "Campo obrigatório")
        Integer custo,
        @Schema(description = "moeda")
        @NotNull(message = "Campo obrigatório")
        Long moeda,
        @Schema(description = "velocidade")
        @NotNull(message = "Campo obrigatório")
        @Size(max = 255, message = "Tamanho máximo excedido")
        String velocidade,
        @Schema(description = "durabilidade")
        @NotNull(message = "Campo obrigatório")
        Long durabilidade
) {
}