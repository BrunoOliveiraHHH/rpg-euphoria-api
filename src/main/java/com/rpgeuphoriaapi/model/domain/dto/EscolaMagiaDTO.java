package com.rpgeuphoriaapi.model.domain.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

@Schema(description = "DTO para EscolaMagia")
public record EscolaMagiaDTO(
        @Schema(description = "idEscola")
        Long idEscola,
        @Schema(description = "nome")
        @NotNull(message = "Campo obrigatório")
        @Size(max = 255, message = "Tamanho máximo excedido")
        String nome
) {
}