package com.rpgeuphoriaapi.model.domain.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

@Schema(description = "DTO para TipoVeiculo")
public record TipoVeiculoDTO(
        @Schema(description = "idTipoVeiculo")
        Long idTipoVeiculo,
        @Schema(description = "nome")
        @NotNull(message = "Campo obrigatório")
        @Size(max = 255, message = "Tamanho máximo excedido")
        String nome
) {
}