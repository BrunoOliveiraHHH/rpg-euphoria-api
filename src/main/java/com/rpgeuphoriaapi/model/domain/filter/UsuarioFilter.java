package com.rpgeuphoriaapi.model.domain.filter;

import com.rpgeuphoriaapi.model.enums.StatusAtivoInativo;
import com.rpgeuphoriaapi.model.enums.StatusOnline;
import com.rpgeuphoriaapi.model.enums.TipoUsuario;
import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Filtro para busca de usuários")
public class UsuarioFilter {
    @Schema(description = "Nome de usuário (busca parcial)")
    private String nomeUsuario;

    @Schema(description = "Email do usuário (busca parcial)")
    private String email;

    @Schema(description = "Nome para exibição (busca parcial)")
    private String nomeExibicao;

    @Schema(description = "Servidor conectado")
    private String servidorConectado;

    @Schema(description = "Status online")
    private StatusOnline statusOnline;

    @Schema(description = "Tipo de usuário")
    private TipoUsuario tipoUsuario;

    @Schema(description = "Status da conta")
    private StatusAtivoInativo ativo;

    @Schema(description = "Data de cadastro inicial")
    private LocalDateTime dataCadastroInicio;

    @Schema(description = "Data de cadastro final")
    private LocalDateTime dataCadastroFim;
}
