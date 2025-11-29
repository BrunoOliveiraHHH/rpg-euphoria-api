package com.rpgeuphoriaapi.model.entity;

import lombok.*;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;

@Entity
@Table(name = "durabilidade")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Entidade Durabilidade")
public class Durabilidade {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_durabilidade")
    @Schema(description = "idDurabilidade", required = true)
    private Long idDurabilidade;

    @Column(name = "descricao", nullable = false)
    @Schema(description = "descricao", required = true)
    @NotNull(message = "Campo obrigatório")
    @Size(max = 255, message = "Tamanho máximo excedido")
    private String descricao;

}