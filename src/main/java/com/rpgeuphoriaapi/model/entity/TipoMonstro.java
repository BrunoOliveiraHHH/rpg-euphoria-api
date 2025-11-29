package com.rpgeuphoriaapi.model.entity;

import lombok.*;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;

@Entity
@Table(name = "tipo_monstro")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Entidade TipoMonstro")
public class TipoMonstro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_tipo_monstro")
    @Schema(description = "idTipoMonstro", required = true)
    private Long idTipoMonstro;

    @Column(name = "nome", nullable = false)
    @Schema(description = "nome", required = true)
    @NotNull(message = "Campo obrigatório")
    @Size(max = 255, message = "Tamanho máximo excedido")
    private String nome;

    @Column(name = "descricao", nullable = false)
    @Schema(description = "descricao", required = true)
    @NotNull(message = "Campo obrigatório")
    private String descricao;

}