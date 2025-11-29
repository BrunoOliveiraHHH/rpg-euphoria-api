package com.rpgeuphoriaapi.model.enums;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Status de conexão do usuário")
public enum StatusOnline {
    @Schema(description = "Usuário online e ativo")
    ONLINE,

    @Schema(description = "Usuário desconectado")
    OFFLINE,

    @Schema(description = "Usuário online mas ausente")
    AUSENTE,

    @Schema(description = "Usuário online mas ocupado")
    OCUPADO,

    @Schema(description = "Usuário online mas invisível para outros")
    INVISIVEL,

    @Schema(description = "Usuário em modo batalha")
    EM_BATALHA,

    @Schema(description = "Usuário em conversa/roleplay")
    EM_CONVERSA
}
