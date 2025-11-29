package com.rpgeuphoriaapi.model.domain.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

@Schema(description = "DTO para Armadura")
public record ArmaduraDTO(
        @Schema(description = "idArmadura")
        Long idArmadura,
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
        @Schema(description = "ca")
        @NotNull(message = "Campo obrigatório")
        @Size(max = 255, message = "Tamanho máximo excedido")
        String ca,
        @Schema(description = "furtv")
        @NotNull(message = "Campo obrigatório")
        @Size(max = 255, message = "Tamanho máximo excedido")
        String furtv,
        @Schema(description = "forca")
        @NotNull(message = "Campo obrigatório")
        @Size(max = 255, message = "Tamanho máximo excedido")
        String forca,
        @Schema(description = "peso")
        @NotNull(message = "Campo obrigatório")
        @Size(max = 255, message = "Tamanho máximo excedido")
        String peso,
        @Schema(description = "durabilidade")
        @NotNull(message = "Campo obrigatório")
        Long durabilidade,
        @Schema(description = "observacao")
        String observacao
) {
}