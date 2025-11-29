package com.rpgeuphoriaapi.model.domain.dto;

import com.rpgeuphoriaapi.model.enums.StatusAtivoInativo;
import com.rpgeuphoriaapi.model.enums.StatusOnline;
import com.rpgeuphoriaapi.model.enums.TipoUsuario;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

@Schema(description = "DTO para transferência de dados do usuário")
public record UsuarioDTO(
        @Schema(description = "ID único do usuário")
        Long id,

        @Schema(description = "Nome de usuário único para login")
        @NotBlank(message = "Nome de usuário é obrigatório")
        @Size(min = 3, max = 50, message = "Nome deve ter entre 3 e 50 caracteres")
        String nome,

        @Schema(description = "Email do usuário")
        @NotBlank(message = "Email é obrigatório")
        @Email(message = "Email deve ser válido")
        String email,

        @Schema(description = "Senha do usuário (opcional para atualizações)")
        @Size(min = 6, message = "Senha deve ter no mínimo 6 caracteres")
        String senha,

        @Schema(description = "Nome para exibição no sistema")
        @Size(max = 100, message = "Nome de exibição deve ter no máximo 100 caracteres")
        String nomeExibicao,

        @Schema(description = "Status de conexão do usuário")
        StatusOnline statusOnline,

        @Schema(description = "Tipo de usuário no sistema")
        TipoUsuario tipoUsuario,

        @Schema(description = "Servidor onde o usuário está conectado")
        String servidorConectado,

        @Schema(description = "Status de ativação da conta")
        StatusAtivoInativo ativo,

        @Schema(description = "Data de cadastro no sistema")
        LocalDateTime dataCadastro,

        @Schema(description = "Se as notificações estão ativas")
        Boolean notificacoesAtivas
) {

    public boolean isNovo() {
        return id == null;
    }

    public boolean temSenha() {
        return senha != null && !senha.trim().isEmpty();
    }
}
