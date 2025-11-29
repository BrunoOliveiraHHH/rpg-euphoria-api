package com.rpgeuphoriaapi.model.domain.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

@Schema(description = "DTO para Magia")
public record MagiaDTO(
        @Schema(description = "idMagia")
        Long idMagia,
        @Schema(description = "nome")
        @NotNull(message = "Campo obrigatório")
        @Size(max = 255, message = "Tamanho máximo excedido")
        String nome,
        @Schema(description = "nivel")
        @NotNull(message = "Campo obrigatório")
        Integer nivel,
        @Schema(description = "escola")
        @NotNull(message = "Campo obrigatório")
        Long escola,
        @Schema(description = "duracao")
        @NotNull(message = "Campo obrigatório")
        @Size(max = 255, message = "Tamanho máximo excedido")
        String duracao,
        @Schema(description = "alcance")
        @NotNull(message = "Campo obrigatório")
        @Size(max = 255, message = "Tamanho máximo excedido")
        String alcance,
        @Schema(description = "tempodeconjuracao")
        @NotNull(message = "Campo obrigatório")
        @Size(max = 255, message = "Tamanho máximo excedido")
        String tempodeconjuracao,
        @Schema(description = "componentes")
        @NotNull(message = "Campo obrigatório")
        String componentes,
        @Schema(description = "descricao")
        @NotNull(message = "Campo obrigatório")
        String descricao
) {
}