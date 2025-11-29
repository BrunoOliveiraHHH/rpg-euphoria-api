package com.rpgeuphoriaapi.model.entity;

import lombok.*;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;

@Entity
@Table(name = "magia")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Entidade Magia")
public class Magia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_magia")
    @Schema(description = "idMagia", required = true)
    private Long idMagia;

    @Column(name = "nome", nullable = false)
    @Schema(description = "nome", required = true)
    @NotNull(message = "Campo obrigatório")
    @Size(max = 255, message = "Tamanho máximo excedido")
    private String nome;

    @Column(name = "nivel", nullable = false)
    @Schema(description = "nivel", required = true)
    @NotNull(message = "Campo obrigatório")
    private Integer nivel;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "escola", referencedColumnName = "id_escola")
    @Schema(description = "escola", required = true)
    private EscolaMagia escola;

    @Column(name = "duracao", nullable = false)
    @Schema(description = "duracao", required = true)
    @NotNull(message = "Campo obrigatório")
    @Size(max = 255, message = "Tamanho máximo excedido")
    private String duracao;

    @Column(name = "alcance", nullable = false)
    @Schema(description = "alcance", required = true)
    @NotNull(message = "Campo obrigatório")
    @Size(max = 255, message = "Tamanho máximo excedido")
    private String alcance;

    @Column(name = "tempodeconjuracao", nullable = false)
    @Schema(description = "tempodeconjuracao", required = true)
    @NotNull(message = "Campo obrigatório")
    @Size(max = 255, message = "Tamanho máximo excedido")
    private String tempodeconjuracao;

    @Column(name = "componentes", nullable = false)
    @Schema(description = "componentes", required = true)
    @NotNull(message = "Campo obrigatório")
    private String componentes;

    @Column(name = "descricao", nullable = false)
    @Schema(description = "descricao", required = true)
    @NotNull(message = "Campo obrigatório")
    private String descricao;

}