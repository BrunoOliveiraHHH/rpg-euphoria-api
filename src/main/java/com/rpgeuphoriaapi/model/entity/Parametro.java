package com.rpgeuphoriaapi.model.entity;

import lombok.*;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;
import java.time.*;

@Entity
@Table(name = "parametro")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Entidade Parametro")
public class Parametro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_parametro")
    @Schema(description = "idParametro", required = true)
    private Long idParametro;

    @Column(name = "nom_parametro", nullable = false)
    @Schema(description = "nomParametro", required = true)
    @NotNull(message = "Campo obrigatório")
    @Size(max = 255, message = "Tamanho máximo excedido")
    private String nomParametro;

    @Column(name = "des_parametro", nullable = false)
    @Schema(description = "desParametro", required = true)
    @NotNull(message = "Campo obrigatório")
    @Size(max = 500, message = "Tamanho máximo excedido")
    private String desParametro;

    @Column(name = "dat_atualizacao", nullable = false)
    @Schema(description = "datAtualizacao", required = true)
    @NotNull(message = "Campo obrigatório")
    private LocalDateTime datAtualizacao;

}