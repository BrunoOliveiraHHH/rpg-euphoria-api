package com.rpgeuphoriaapi.model.domain.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

@Schema(description = "DTO para NdMonstro")
public record NdMonstroDTO(
        @Schema(description = "idNdMonstro")
        Long idNdMonstro,
        @Schema(description = "nd")
        @NotNull(message = "Campo obrigatório")
        @Size(max = 255, message = "Tamanho máximo excedido")
        String nd,
        @Schema(description = "bp")
        @NotNull(message = "Campo obrigatório")
        @Size(max = 255, message = "Tamanho máximo excedido")
        String bp,
        @Schema(description = "xp")
        @NotNull(message = "Campo obrigatório")
        @Size(max = 255, message = "Tamanho máximo excedido")
        String xp
) {
}