package com.rpgeuphoriaapi.model.entity;

import lombok.*;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;

@Entity
@Table(name = "arma")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Entidade Arma")
public class Arma {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_arma")
    @Schema(description = "idArma", required = true)
    private Long idArma;

    @Column(name = "nome", nullable = false)
    @Schema(description = "nome", required = true)
    @NotNull(message = "Campo obrigatório")
    @Size(max = 255, message = "Tamanho máximo excedido")
    private String nome;

    @Column(name = "custo", nullable = false)
    @Schema(description = "custo", required = true)
    @NotNull(message = "Campo obrigatório")
    private Integer custo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "moeda", referencedColumnName = "id_moeda")
    @Schema(description = "moeda", required = true)
    private Moeda moeda;

    @Column(name = "dano", nullable = false)
    @Schema(description = "dano", required = true)
    @NotNull(message = "Campo obrigatório")
    @Size(max = 255, message = "Tamanho máximo excedido")
    private String dano;

    @Column(name = "tipo_de_dano", nullable = false)
    @Schema(description = "tipoDeDano", required = true)
    @NotNull(message = "Campo obrigatório")
    @Size(max = 255, message = "Tamanho máximo excedido")
    private String tipoDeDano;

    @Column(name = "peso", nullable = false)
    @Schema(description = "peso", required = true)
    @NotNull(message = "Campo obrigatório")
    @Size(max = 255, message = "Tamanho máximo excedido")
    private String peso;

    @Column(name = "propriedade", nullable = false)
    @Schema(description = "propriedade", required = true)
    @NotNull(message = "Campo obrigatório")
    @Size(max = 255, message = "Tamanho máximo excedido")
    private String propriedade;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "durabilidade", referencedColumnName = "id_durabilidade")
    @Schema(description = "durabilidade", required = true)
    private Durabilidade durabilidade;

    @Column(name = "efeitos", nullable = false)
    @Schema(description = "efeitos", required = true)
    @NotNull(message = "Campo obrigatório")
    @Size(max = 255, message = "Tamanho máximo excedido")
    private String efeitos;

    @Column(name = "observacao", nullable = false)
    @Schema(description = "observacao", required = true)
    @NotNull(message = "Campo obrigatório")
    @Size(max = 255, message = "Tamanho máximo excedido")
    private String observacao;

}