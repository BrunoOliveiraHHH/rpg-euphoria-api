package com.rpgeuphoriaapi.model.entity;

import com.rpgeuphoriaapi.model.enums.StatusAtivoInativo;
import com.rpgeuphoriaapi.model.enums.StatusOnline;
import com.rpgeuphoriaapi.model.enums.TipoUsuario;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "usuario")
@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Entidade Usuario para sistema de RPG Online")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    @Schema(description = "ID único do usuário")
    private Long id;

    @Column(name = "nome", unique = true, nullable = false)
    @Schema(description = "Nome de usuário único para login")
    @NotNull(message = "Campo obrigatório")
    @Size(max = 50, message = "Tamanho máximo de 50 caracteres")
    private String nome;

    @Column(name = "email", unique = true, nullable = false)
    @Schema(description = "Email do usuário")
    @Size(max = 150, message = "Tamanho máximo excedido")
    private String email;

    @Column(name = "senha", nullable = false)
    @Schema(description = "Senha criptografada")
    @NotNull(message = "Campo obrigatório")
    @Size(max = 255, message = "Tamanho máximo excedido")
    private String senha;

    // Informações do perfil
    @Column(name = "nome_exibicao")
    @Schema(description = "Nome para exibição no sistema")
    @Size(max = 100, message = "Tamanho máximo de 100 caracteres")
    private String nomeExibicao;

    // Status online e roles
    @Enumerated(EnumType.STRING)
    @Column(name = "status_online", nullable = false)
    @Schema(description = "Status de conexão do usuário")
    private StatusOnline statusOnline;

    @Enumerated(EnumType.STRING)
    @Column(name = "tipo_usuario", nullable = false)
    @Schema(description = "Tipo de usuário no sistema")
    private TipoUsuario tipoUsuario;

    @Column(name = "servidor_conectado")
    @Schema(description = "Servidor onde o usuário está conectado")
    private String servidorConectado;

    // Configurações de conta
    @Column(name = "ativo")
    @Schema(description = "Status de ativação da conta")
    @Enumerated(EnumType.STRING)
    private StatusAtivoInativo ativo;

    @Column(name = "data_cadastro")
    @Schema(description = "Data de cadastro no sistema")
    private LocalDateTime dataCadastro;

    // Preferências e configurações
    @Column(name = "notificacoes_ativas")
    @Schema(description = "Se as notificações estão ativas")
    private Boolean notificacoesAtivas;

    // Métodos auxiliares
    public Boolean isAtivo() {
        return this.ativo == StatusAtivoInativo.ATIVO;
    }

    public Boolean isOnline() {
        return this.statusOnline == StatusOnline.ONLINE;
    }

    public Boolean isGameMaster() {
        return this.tipoUsuario == TipoUsuario.GAME_MASTER ||
                this.tipoUsuario == TipoUsuario.ADMIN;
    }
}
