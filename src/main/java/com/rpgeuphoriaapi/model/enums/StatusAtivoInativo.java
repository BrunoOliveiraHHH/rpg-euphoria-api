package com.rpgeuphoriaapi.model.enums;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Status de ativação da conta")
public enum StatusAtivoInativo {
    @Schema(description = "Conta ativa e liberada")
    ATIVO,

    @Schema(description = "Conta inativa por inatividade")
    INATIVO,

    @Schema(description = "Conta suspensa temporariamente")
    SUSPENSO,

    @Schema(description = "Conta permanentemente banida")
    BANIDO,

    @Schema(description = "Aguardando confirmação de email")
    AGUARDANDO_CONFIRMACAO,

    @Schema(description = "Conta desativada pelo usuário")
    DESATIVADO
}
