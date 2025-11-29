package com.rpgeuphoriaapi.model.entity;

import lombok.*;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;

@Entity
@Table(name = "escola_magia")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Entidade EscolaMagia")
public class EscolaMagia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_escola")
    @Schema(description = "idEscola", required = true)
    private Long idEscola;

    @Column(name = "nome", nullable = false)
    @Schema(description = "nome", required = true)
    @NotNull(message = "Campo obrigatório")
    @Size(max = 255, message = "Tamanho máximo excedido")
    private String nome;

}