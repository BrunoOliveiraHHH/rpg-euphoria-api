package com.rpgeuphoriaapi.model.entity;

import lombok.*;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;

@Entity
@Table(name = "nd_monstro")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Entidade NdMonstro")
public class NdMonstro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_nd_monstro")
    @Schema(description = "idNdMonstro", required = true)
    private Long idNdMonstro;

    @Column(name = "nd", nullable = false)
    @Schema(description = "nd", required = true)
    @NotNull(message = "Campo obrigatório")
    @Size(max = 255, message = "Tamanho máximo excedido")
    private String nd;

    @Column(name = "bp", nullable = false)
    @Schema(description = "bp", required = true)
    @NotNull(message = "Campo obrigatório")
    @Size(max = 255, message = "Tamanho máximo excedido")
    private String bp;

    @Column(name = "xp", nullable = false)
    @Schema(description = "xp", required = true)
    @NotNull(message = "Campo obrigatório")
    @Size(max = 255, message = "Tamanho máximo excedido")
    private String xp;

}