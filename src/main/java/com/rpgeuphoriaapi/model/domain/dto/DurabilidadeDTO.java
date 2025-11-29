package com.rpgeuphoriaapi.model.domain.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

@Schema(description = "DTO para Durabilidade")
public record DurabilidadeDTO(
        @Schema(description = "idDurabilidade")
        Long idDurabilidade,
        @Schema(description = "descricao")
        @NotNull(message = "Campo obrigatório")
        @Size(max = 255, message = "Tamanho máximo excedido")
        String descricao
) {
}