package com.rpgeuphoriaapi.model.entity;

import lombok.*;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;

@Entity
@Table(name = "monstro")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Entidade Monstro")
public class Monstro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_monstro")
    @Schema(description = "idMonstro", required = true)
    private Long idMonstro;

    @Column(name = "nome", nullable = false)
    @Schema(description = "nome", required = true)
    @NotNull(message = "Campo obrigatório")
    @Size(max = 255, message = "Tamanho máximo excedido")
    private String nome;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tipo", referencedColumnName = "id_tipo_monstro")
    @Schema(description = "tipo", required = true)
    private TipoMonstro tipo;

    @Column(name = "tamanho", nullable = false)
    @Schema(description = "tamanho", required = true)
    @NotNull(message = "Campo obrigatório")
    @Size(max = 255, message = "Tamanho máximo excedido")
    private String tamanho;

    @Column(name = "tendencia", nullable = false)
    @Schema(description = "tendencia", required = true)
    @NotNull(message = "Campo obrigatório")
    @Size(max = 255, message = "Tamanho máximo excedido")
    private String tendencia;

    @Column(name = "hp", nullable = false)
    @Schema(description = "hp", required = true)
    @NotNull(message = "Campo obrigatório")
    @Size(max = 255, message = "Tamanho máximo excedido")
    private String hp;

    @Column(name = "ca", nullable = false)
    @Schema(description = "ca", required = true)
    @NotNull(message = "Campo obrigatório")
    @Size(max = 255, message = "Tamanho máximo excedido")
    private String ca;

    @Column(name = "desloc_t", nullable = false)
    @Schema(description = "deslocT", required = true)
    @NotNull(message = "Campo obrigatório")
    @Size(max = 255, message = "Tamanho máximo excedido")
    private String deslocT;

    @Column(name = "desloc_e")
    @Schema(description = "deslocE")
    @Size(max = 255, message = "Tamanho máximo excedido")
    private String deslocE;

    @Column(name = "desloc_n")
    @Schema(description = "deslocN")
    @Size(max = 255, message = "Tamanho máximo excedido")
    private String deslocN;

    @Column(name = "desloc_v")
    @Schema(description = "deslocV")
    @Size(max = 255, message = "Tamanho máximo excedido")
    private String deslocV;

    @Column(name = "desloc_s")
    @Schema(description = "deslocS")
    @Size(max = 255, message = "Tamanho máximo excedido")
    private String deslocS;

    @Column(name = "bp", nullable = false)
    @Schema(description = "bp", required = true)
    @NotNull(message = "Campo obrigatório")
    @Size(max = 255, message = "Tamanho máximo excedido")
    private String bp;

    @Column(name = "stre", nullable = false)
    @Schema(description = "stre", required = true)
    @NotNull(message = "Campo obrigatório")
    @Size(max = 255, message = "Tamanho máximo excedido")
    private String stre;

    @Column(name = "dex", nullable = false)
    @Schema(description = "dex", required = true)
    @NotNull(message = "Campo obrigatório")
    @Size(max = 255, message = "Tamanho máximo excedido")
    private String dex;

    @Column(name = "con", nullable = false)
    @Schema(description = "con", required = true)
    @NotNull(message = "Campo obrigatório")
    @Size(max = 255, message = "Tamanho máximo excedido")
    private String con;

    @Column(name = "inte", nullable = false)
    @Schema(description = "inte", required = true)
    @NotNull(message = "Campo obrigatório")
    @Size(max = 255, message = "Tamanho máximo excedido")
    private String inte;

    @Column(name = "wis", nullable = false)
    @Schema(description = "wis", required = true)
    @NotNull(message = "Campo obrigatório")
    @Size(max = 255, message = "Tamanho máximo excedido")
    private String wis;

    @Column(name = "cha", nullable = false)
    @Schema(description = "cha", required = true)
    @NotNull(message = "Campo obrigatório")
    @Size(max = 255, message = "Tamanho máximo excedido")
    private String cha;

    @Column(name = "nd", nullable = false)
    @Schema(description = "nd", required = true)
    @NotNull(message = "Campo obrigatório")
    @Size(max = 255, message = "Tamanho máximo excedido")
    private String nd;

    @Column(name = "tracos", nullable = false)
    @Schema(description = "tracos", required = true)
    @NotNull(message = "Campo obrigatório")
    private String tracos;

    @Column(name = "pericias", nullable = false)
    @Schema(description = "pericias", required = true)
    @NotNull(message = "Campo obrigatório")
    private String pericias;

    @Column(name = "caracteristicas", nullable = false)
    @Schema(description = "caracteristicas", required = true)
    @NotNull(message = "Campo obrigatório")
    private String caracteristicas;

    @Column(name = "acoes", nullable = false)
    @Schema(description = "acoes", required = true)
    @NotNull(message = "Campo obrigatório")
    private String acoes;

    @Column(name = "acoeslendarias")
    @Schema(description = "acoeslendarias")
    private String acoeslendarias;

}