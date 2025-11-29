package com.rpgeuphoriaapi.model.enums;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Tipo de usuário no sistema")
public enum TipoUsuario {
    @Schema(description = "Usuário jogador comum")
    JOGADOR,

    @Schema(description = "Mestre de RPG com privilégios")
    GAME_MASTER,

    @Schema(description = "Administrador do sistema")
    ADMIN,

    @Schema(description = "Moderador da comunidade")
    MODERADOR,

    @Schema(description = "Usuário com acesso a APIs")
    DESENVOLVEDOR,

    @Schema(description = "Usuário com acesso premium")
    VIP
}
