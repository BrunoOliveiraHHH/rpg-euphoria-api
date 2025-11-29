package com.rpgeuphoriaapi.model.domain.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

@Schema(description = "DTO para TipoMonstro")
public record TipoMonstroDTO(
        @Schema(description = "idTipoMonstro")
        Long idTipoMonstro,
        @Schema(description = "nome")
        @NotNull(message = "Campo obrigatório")
        @Size(max = 255, message = "Tamanho máximo excedido")
        String nome,
        @Schema(description = "descricao")
        @NotNull(message = "Campo obrigatório")
        String descricao
) {
}