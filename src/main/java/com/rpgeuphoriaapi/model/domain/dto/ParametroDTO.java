package com.rpgeuphoriaapi.model.domain.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import java.time.*;

@Schema(description = "DTO para Parametro")
public record ParametroDTO(
        @Schema(description = "idParametro")
        Long idParametro,
        @Schema(description = "nomParametro")
        @NotNull(message = "Campo obrigatório")
        @Size(max = 255, message = "Tamanho máximo excedido")
        String nomParametro,
        @Schema(description = "desParametro")
        @NotNull(message = "Campo obrigatório")
        @Size(max = 500, message = "Tamanho máximo excedido")
        String desParametro,
        @Schema(description = "datAtualizacao")
        @NotNull(message = "Campo obrigatório")
        LocalDateTime datAtualizacao
) {
}