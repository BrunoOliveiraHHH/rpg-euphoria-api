package com.rpgeuphoriaapi.model.entity;

import lombok.*;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;
import java.time.*;

@Entity
@Table(name = "mensagens")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Schema(description = "Entidade Mensagens")
public class Mensagens {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cod_msg")
    @Schema(description = "codMsg", required = true)
    private Long codMsg;

    @Column(name = "des_msg", nullable = false)
    @Schema(description = "desMsg", required = true)
    @NotNull(message = "Campo obrigatório")
    @Size(max = 255, message = "Tamanho máximo excedido")
    private String desMsg;

    @Column(name = "dat_insercao", nullable = false)
    @Schema(description = "datInsercao", required = true)
    @NotNull(message = "Campo obrigatório")
    private LocalDateTime datInsercao;

}