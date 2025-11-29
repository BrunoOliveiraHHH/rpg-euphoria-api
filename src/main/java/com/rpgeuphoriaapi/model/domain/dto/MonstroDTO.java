package com.rpgeuphoriaapi.model.domain.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

@Schema(description = "DTO para Monstro")
public record MonstroDTO(
        @Schema(description = "idMonstro")
        Long idMonstro,
        @Schema(description = "nome")
        @NotNull(message = "Campo obrigatório")
        @Size(max = 255, message = "Tamanho máximo excedido")
        String nome,
        @Schema(description = "tipo")
        @NotNull(message = "Campo obrigatório")
        Long tipo,
        @Schema(description = "tamanho")
        @NotNull(message = "Campo obrigatório")
        @Size(max = 255, message = "Tamanho máximo excedido")
        String tamanho,
        @Schema(description = "tendencia")
        @NotNull(message = "Campo obrigatório")
        @Size(max = 255, message = "Tamanho máximo excedido")
        String tendencia,
        @Schema(description = "hp")
        @NotNull(message = "Campo obrigatório")
        @Size(max = 255, message = "Tamanho máximo excedido")
        String hp,
        @Schema(description = "ca")
        @NotNull(message = "Campo obrigatório")
        @Size(max = 255, message = "Tamanho máximo excedido")
        String ca,
        @Schema(description = "deslocT")
        @NotNull(message = "Campo obrigatório")
        @Size(max = 255, message = "Tamanho máximo excedido")
        String deslocT,
        @Schema(description = "deslocE")
        @Size(max = 255, message = "Tamanho máximo excedido")
        String deslocE,
        @Schema(description = "deslocN")
        @Size(max = 255, message = "Tamanho máximo excedido")
        String deslocN,
        @Schema(description = "deslocV")
        @Size(max = 255, message = "Tamanho máximo excedido")
        String deslocV,
        @Schema(description = "deslocS")
        @Size(max = 255, message = "Tamanho máximo excedido")
        String deslocS,
        @Schema(description = "bp")
        @NotNull(message = "Campo obrigatório")
        @Size(max = 255, message = "Tamanho máximo excedido")
        String bp,
        @Schema(description = "stre")
        @NotNull(message = "Campo obrigatório")
        @Size(max = 255, message = "Tamanho máximo excedido")
        String stre,
        @Schema(description = "dex")
        @NotNull(message = "Campo obrigatório")
        @Size(max = 255, message = "Tamanho máximo excedido")
        String dex,
        @Schema(description = "con")
        @NotNull(message = "Campo obrigatório")
        @Size(max = 255, message = "Tamanho máximo excedido")
        String con,
        @Schema(description = "inte")
        @NotNull(message = "Campo obrigatório")
        @Size(max = 255, message = "Tamanho máximo excedido")
        String inte,
        @Schema(description = "wis")
        @NotNull(message = "Campo obrigatório")
        @Size(max = 255, message = "Tamanho máximo excedido")
        String wis,
        @Schema(description = "cha")
        @NotNull(message = "Campo obrigatório")
        @Size(max = 255, message = "Tamanho máximo excedido")
        String cha,
        @Schema(description = "nd")
        @NotNull(message = "Campo obrigatório")
        @Size(max = 255, message = "Tamanho máximo excedido")
        String nd,
        @Schema(description = "tracos")
        @NotNull(message = "Campo obrigatório")
        String tracos,
        @Schema(description = "pericias")
        @NotNull(message = "Campo obrigatório")
        String pericias,
        @Schema(description = "caracteristicas")
        @NotNull(message = "Campo obrigatório")
        String caracteristicas,
        @Schema(description = "acoes")
        @NotNull(message = "Campo obrigatório")
        String acoes,
        @Schema(description = "acoeslendarias")
        String acoeslendarias
) {
}