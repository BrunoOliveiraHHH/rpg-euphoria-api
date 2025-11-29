package com.rpgeuphoriaapi.model.domain.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

@Schema(description = "DTO para Arma")
public record ArmaDTO(
        @Schema(description = "idArma")
        Long idArma,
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
        @Schema(description = "dano")
        @NotNull(message = "Campo obrigatório")
        @Size(max = 255, message = "Tamanho máximo excedido")
        String dano,
        @Schema(description = "tipoDeDano")
        @NotNull(message = "Campo obrigatório")
        @Size(max = 255, message = "Tamanho máximo excedido")
        String tipoDeDano,
        @Schema(description = "peso")
        @NotNull(message = "Campo obrigatório")
        @Size(max = 255, message = "Tamanho máximo excedido")
        String peso,
        @Schema(description = "propriedade")
        @NotNull(message = "Campo obrigatório")
        @Size(max = 255, message = "Tamanho máximo excedido")
        String propriedade,
        @Schema(description = "durabilidade")
        @NotNull(message = "Campo obrigatório")
        Long durabilidade,
        @Schema(description = "efeitos")
        @NotNull(message = "Campo obrigatório")
        @Size(max = 255, message = "Tamanho máximo excedido")
        String efeitos,
        @Schema(description = "observacao")
        @NotNull(message = "Campo obrigatório")
        @Size(max = 255, message = "Tamanho máximo excedido")
        String observacao
) {
}