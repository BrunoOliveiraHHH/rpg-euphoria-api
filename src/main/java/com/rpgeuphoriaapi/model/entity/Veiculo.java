package com.rpgeuphoriaapi.model.entity;

import lombok.*;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;

@Entity
@Table(name = "veiculo")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Entidade Veiculo")
public class Veiculo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_veiculo")
    @Schema(description = "idVeiculo", required = true)
    private Long idVeiculo;

    @Column(name = "nome", nullable = false)
    @Schema(description = "nome", required = true)
    @NotNull(message = "Campo obrigatório")
    @Size(max = 255, message = "Tamanho máximo excedido")
    private String nome;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tipo", referencedColumnName = "id_tipo_veiculo")
    @Schema(description = "tipo", required = true)
    private TipoVeiculo tipo;

    @Column(name = "custo", nullable = false)
    @Schema(description = "custo", required = true)
    @NotNull(message = "Campo obrigatório")
    private Integer custo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "moeda", referencedColumnName = "id_moeda")
    @Schema(description = "moeda", required = true)
    private Moeda moeda;

    @Column(name = "velocidade", nullable = false)
    @Schema(description = "velocidade", required = true)
    @NotNull(message = "Campo obrigatório")
    @Size(max = 255, message = "Tamanho máximo excedido")
    private String velocidade;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "durabilidade", referencedColumnName = "id_durabilidade")
    @Schema(description = "durabilidade", required = true)
    private Durabilidade durabilidade;

}