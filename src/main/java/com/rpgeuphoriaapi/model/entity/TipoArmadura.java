package com.rpgeuphoriaapi.model.entity;

import lombok.*;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;

@Entity
@Table(name = "tipo_armadura")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Entidade TipoArmadura")
public class TipoArmadura {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_tipo_armadura")
    @Schema(description = "idTipoArmadura", required = true)
    private Long idTipoArmadura;

    @Column(name = "nome", nullable = false)
    @Schema(description = "nome", required = true)
    @NotNull(message = "Campo obrigatório")
    @Size(max = 255, message = "Tamanho máximo excedido")
    private String nome;

}