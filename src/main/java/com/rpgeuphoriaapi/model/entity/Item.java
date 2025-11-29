package com.rpgeuphoriaapi.model.entity;

import lombok.*;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;

@Entity
@Table(name = "item")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Entidade Item")
public class Item {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_item")
    @Schema(description = "idItem", required = true)
    private Long idItem;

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

    @Column(name = "peso", nullable = false)
    @Schema(description = "peso", required = true)
    @NotNull(message = "Campo obrigatório")
    @Size(max = 255, message = "Tamanho máximo excedido")
    private String peso;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "durabilidade", referencedColumnName = "id_durabilidade")
    @Schema(description = "durabilidade", required = true)
    private Durabilidade durabilidade;

    @Column(name = "descricao")
    @Schema(description = "descricao")
    private String descricao;

}