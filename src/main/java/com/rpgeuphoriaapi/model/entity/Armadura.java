package com.rpgeuphoriaapi.model.entity;

import lombok.*;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;

@Entity
@Table(name = "armadura")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Entidade Armadura")
public class Armadura {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_armadura")
    @Schema(description = "idArmadura", required = true)
    private Long idArmadura;

    @Column(name = "nome", nullable = false)
    @Schema(description = "nome", required = true)
    @NotNull(message = "Campo obrigatório")
    @Size(max = 255, message = "Tamanho máximo excedido")
    private String nome;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tipo", referencedColumnName = "id_tipo_armadura")
    @Schema(description = "tipo", required = true)
    private TipoArmadura tipo;

    @Column(name = "custo", nullable = false)
    @Schema(description = "custo", required = true)
    @NotNull(message = "Campo obrigatório")
    private Integer custo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "moeda", referencedColumnName = "id_moeda")
    @Schema(description = "moeda", required = true)
    private Moeda moeda;

    @Column(name = "ca", nullable = false)
    @Schema(description = "ca", required = true)
    @NotNull(message = "Campo obrigatório")
    @Size(max = 255, message = "Tamanho máximo excedido")
    private String ca;

    @Column(name = "furtv", nullable = false)
    @Schema(description = "furtv", required = true)
    @NotNull(message = "Campo obrigatório")
    @Size(max = 255, message = "Tamanho máximo excedido")
    private String furtv;

    @Column(name = "forca", nullable = false)
    @Schema(description = "forca", required = true)
    @NotNull(message = "Campo obrigatório")
    @Size(max = 255, message = "Tamanho máximo excedido")
    private String forca;

    @Column(name = "peso", nullable = false)
    @Schema(description = "peso", required = true)
    @NotNull(message = "Campo obrigatório")
    @Size(max = 255, message = "Tamanho máximo excedido")
    private String peso;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "durabilidade", referencedColumnName = "id_durabilidade")
    @Schema(description = "durabilidade", required = true)
    private Durabilidade durabilidade;

    @Column(name = "observacao")
    @Schema(description = "observacao")
    private String observacao;

}