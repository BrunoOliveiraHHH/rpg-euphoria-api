package com.rpgeuphoriaapi.model.domain.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

@Schema(description = "DTO para Item")
public record ItemDTO(
        @Schema(description = "idItem")
        Long idItem,
        @Schema(description = "nome")
        @NotNull(message = "Campo obrigatório")
        @Size(max = 255, message = "Tamanho máximo excedido")
        String nome,
        @Schema(description = "custo")
        @NotNull(message = "Campo obrigatório")
        Integer custo,
        @Schema(description = "moeda")
        @NotNull(message = "Campo obrigatório")
        Long moeda,
        @Schema(description = "peso")
        @NotNull(message = "Campo obrigatório")
        @Size(max = 255, message = "Tamanho máximo excedido")
        String peso,
        @Schema(description = "durabilidade")
        @NotNull(message = "Campo obrigatório")
        Long durabilidade,
        @Schema(description = "descricao")
        String descricao
) {
}