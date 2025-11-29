package com.rpgeuphoriaapi.model.domain.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;
import java.time.*;

@Schema(description = "DTO para Mensagens")
public record MensagensDTO(
        @Schema(description = "codMsg")
        Long codMsg,
        @Schema(description = "desMsg")
        @NotNull(message = "Campo obrigatório")
        @Size(max = 255, message = "Tamanho máximo excedido")
        String desMsg,
        @Schema(description = "datInsercao")
        @NotNull(message = "Campo obrigatório")
        LocalDateTime datInsercao
) {
}